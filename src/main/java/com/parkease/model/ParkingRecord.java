package com.parkease.model;
import java.time.LocalDateTime;
public class ParkingRecord {
 private final long id; private final String plate,owner,spaceId,status; private final LocalDateTime checkIn,checkOut; private final double fee;
 public ParkingRecord(long id,String plate,String owner,String spaceId,LocalDateTime checkIn,LocalDateTime checkOut,double fee,String status){
  this.id=id;this.plate=plate;this.owner=owner;this.spaceId=spaceId;this.checkIn=checkIn;this.checkOut=checkOut;this.fee=fee;this.status=status;
 }
 public long getId(){return id;} public String getPlate(){return plate;} public String getOwner(){return owner;}
 public String getSpaceId(){return spaceId;} public LocalDateTime getCheckIn(){return checkIn;}
 public LocalDateTime getCheckOut(){return checkOut;} public double getFee(){return fee;} public String getStatus(){return status;}
}
