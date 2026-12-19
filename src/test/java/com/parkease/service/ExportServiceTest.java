package com.parkease.service;

import com.parkease.model.ParkingRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ExportServiceTest {
    @TempDir Path temp;
    private ParkingRecord sample() {
        return new ParkingRecord(7, "ABC 123", "Ali Hassan", "P1",
                LocalDateTime.of(2026, 12, 19, 10, 0),
                LocalDateTime.of(2026, 12, 19, 11, 0), 2.0, "COMPLETED");
    }
    @Test void exportsJson() throws Exception {
        Path out = temp.resolve("records.json");
        new ExportService().json(List.of(sample()), out);
        String json = Files.readString(out);
        assertTrue(json.contains("ABC 123"));
        assertTrue(json.contains("COMPLETED"));
    }
    @Test void exportsCsvAndEscapesQuotes() throws Exception {
        ParkingRecord record = new ParkingRecord(8, "XYZ 9", "Ali \"A\" Hassan", "P2",
                LocalDateTime.of(2026, 12, 19, 10, 0), null, 0.0, "PARKED");
        Path out = temp.resolve("records.csv");
        new ExportService().csv(List.of(record), out);
        String csv = Files.readString(out);
        assertTrue(csv.startsWith("ID,Plate,Owner,Space"));
        assertTrue(csv.contains("Ali \"\"A\"\" Hassan"));
    }
}
