package com.parkease.model;

import java.time.LocalDateTime;

public class ParkingRecord {
    private long id;
    private String plate, owner, spot, status;
    private LocalDateTime entryTime, exitTime;
    private double fee;
    public ParkingRecord() {}
    public ParkingRecord(long id, String plate, String owner, String spot, LocalDateTime entryTime, LocalDateTime exitTime, String status, double fee) {
        this.id=id; this.plate=plate; this.owner=owner; this.spot=spot; this.entryTime=entryTime; this.exitTime=exitTime; this.status=status; this.fee=fee;
    }
    public long getId(){return id;} public void setId(long v){id=v;}
    public String getPlate(){return plate;} public void setPlate(String v){plate=v;}
    public String getOwner(){return owner;} public void setOwner(String v){owner=v;}
    public String getSpot(){return spot;} public void setSpot(String v){spot=v;}
    public LocalDateTime getEntryTime(){return entryTime;} public void setEntryTime(LocalDateTime v){entryTime=v;}
    public LocalDateTime getExitTime(){return exitTime;} public void setExitTime(LocalDateTime v){exitTime=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public double getFee(){return fee;} public void setFee(double v){fee=v;}
}