package com.parkease.service;

import com.parkease.model.ParkingRecord;
import com.parkease.repository.ParkingRepository;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ParkingServiceTest {
    static class FakeRepository extends ParkingRepository {
        final List<ParkingRecord> records = new ArrayList<>();
        int capacity = 2;
        double rate = 2.0;
        long nextId = 1;

        @Override public Optional<ParkingRecord> activeAt(String space) {
            return records.stream().filter(r -> r.getStatus().equals("PARKED")
                    && r.getSpaceId().equalsIgnoreCase(space)).findFirst();
        }
        @Override public List<ParkingRecord> active() {
            return records.stream().filter(r -> r.getStatus().equals("PARKED")).toList();
        }
        @Override public long insert(String plate, String owner, String space) {
            long id = nextId++;
            records.add(new ParkingRecord(id, plate, owner, space, LocalDateTime.now(),
                    null, 0, "PARKED"));
            return id;
        }
        @Override public double setting(String key, double fallback) {
            return key.equals("capacity") ? capacity : rate;
        }
        @Override public void settings(int newCapacity, double newRate) {
            capacity = newCapacity;
            rate = newRate;
        }
        @Override public void finish(long id, double fee) throws SQLException {
            for (int i = 0; i < records.size(); i++) {
                ParkingRecord r = records.get(i);
                if (r.getId() == id && r.getStatus().equals("PARKED")) {
                    records.set(i, new ParkingRecord(r.getId(), r.getPlate(), r.getOwner(),
                            r.getSpaceId(), r.getCheckIn(), LocalDateTime.now(), fee, "COMPLETED"));
                    return;
                }
            }
            throw new SQLException("Session is no longer active.");
        }
        @Override public Optional<ParkingRecord> activeById(long id) {
            return records.stream().filter(r -> r.getId() == id && r.getStatus().equals("PARKED"))
                    .findFirst();
        }
    }

    @Test void checkInNormalizesPlateAndStoresRecord() throws Exception {
        FakeRepository repo = new FakeRepository();
        long id = new ParkingService(repo).checkIn("abc 123", "Ali Hassan", "p1");
        assertEquals(1, id);
        assertEquals("ABC 123", repo.records.get(0).getPlate());
        assertEquals("P1", repo.records.get(0).getSpaceId());
    }

    @Test void checkInRejectsOccupiedSpace() throws Exception {
        FakeRepository repo = new FakeRepository();
        ParkingService service = new ParkingService(repo);
        service.checkIn("ABC123", "Ali Hassan", "P1");
        assertThrows(IllegalArgumentException.class,
                () -> service.checkIn("XYZ123", "Sara Ali", "P1"));
    }

    @Test void checkInRejectsWhenCapacityIsReached() throws Exception {
        FakeRepository repo = new FakeRepository();
        ParkingService service = new ParkingService(repo);
        service.checkIn("ABC123", "Ali Hassan", "P1");
        service.checkIn("XYZ123", "Sara Ali", "P2");
        assertThrows(IllegalArgumentException.class,
                () -> service.checkIn("LMN123", "Omar Ali", "P3"));
    }

    @Test void settingsRejectInvalidCapacityAndRate() {
        FakeRepository repo = new FakeRepository();
        ParkingService service = new ParkingService(repo);
        assertThrows(IllegalArgumentException.class, () -> service.saveSettings(0, 2));
        assertThrows(IllegalArgumentException.class, () -> service.saveSettings(10, 0));
        assertThrows(IllegalArgumentException.class, () -> service.saveSettings(10, Double.NaN));
    }
}
