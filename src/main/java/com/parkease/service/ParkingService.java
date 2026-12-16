package com.parkease.service;

import com.parkease.model.ParkingRecord;
import com.parkease.repository.ParkingRepository;
import com.parkease.util.AppLogger;
import com.parkease.util.Validation;
import java.sql.SQLException;
import java.time.*;
import java.util.*;

public class ParkingService {
    private final ParkingRepository repo;
    public ParkingService(ParkingRepository repo){this.repo=repo;}
    public List<ParkingRecord> list(String filter)throws SQLException{return repo.findAll(filter);}
    public void checkIn(String plate,String owner,String spot)throws Exception{
        plate=Validation.plate(plate); owner=Validation.required(owner,"Owner name"); final String normalizedSpot=Validation.spot(spot);
        int capacity=Integer.parseInt(repo.setting("capacity","20"));
        if(repo.countActive()>=capacity)throw new IllegalStateException("Parking lot is full.");
        if(repo.findActiveByPlate(plate).isPresent())throw new IllegalStateException("This vehicle is already parked.");
        if(repo.findAll("").stream().anyMatch(x->x.getStatus().equals("PARKED")&&x.getSpot().equalsIgnoreCase(normalizedSpot)))throw new IllegalStateException("This parking spot is occupied.");
        repo.insert(new ParkingRecord(0,plate,owner,normalizedSpot,LocalDateTime.now(),null,"PARKED",0)); AppLogger.info("Vehicle checked in: "+plate+" at "+spot);
    }
    public double checkOut(long id)throws Exception{
        ParkingRecord x=repo.findAll("").stream().filter(a->a.getId()==id&&a.getStatus().equals("PARKED")).findFirst().orElseThrow(()->new IllegalStateException("Active parking record not found."));
        LocalDateTime now=LocalDateTime.now(); double rate=Double.parseDouble(repo.setting("hourly_rate","2.00")); double fee=FeeCalculator.calculate(x.getEntryTime(),now,rate);
        repo.checkout(id,now,fee);AppLogger.info("Vehicle checked out: "+x.getPlate()+", fee="+fee);return fee;
    }
    public void delete(long id)throws SQLException{repo.delete(id);AppLogger.info("Record deleted: "+id);}
    public int capacity()throws SQLException{return Integer.parseInt(repo.setting("capacity","20"));}
    public int occupied()throws SQLException{return repo.countActive();}
    public double todayRevenue()throws SQLException{return repo.revenue();}
    public double rate()throws SQLException{return Double.parseDouble(repo.setting("hourly_rate","2.00"));}
    public void updateSettings(int capacity,double rate)throws Exception{if(capacity<1||capacity>10000)throw new IllegalArgumentException("Capacity must be between 1 and 10000.");if(rate<0||rate>100000)throw new IllegalArgumentException("Hourly rate is outside the allowed range.");if(capacity<occupied())throw new IllegalArgumentException("Capacity cannot be lower than the currently occupied spaces.");repo.saveSetting("capacity",String.valueOf(capacity));repo.saveSetting("hourly_rate",String.valueOf(rate));}
}