package com.parkease.repository;

import com.parkease.db.Database;
import com.parkease.model.ParkingRecord;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingRepository {
    private final Database db;
    public ParkingRepository(Database db){this.db=db;}
    private ParkingRecord map(ResultSet r)throws SQLException{return new ParkingRecord(r.getLong("id"),r.getString("plate"),r.getString("owner"),r.getString("spot"),LocalDateTime.parse(r.getString("entry_time")),r.getString("exit_time")==null?null:LocalDateTime.parse(r.getString("exit_time")),r.getString("status"),r.getDouble("fee"));}
    public List<ParkingRecord> findAll(String filter)throws SQLException{
        String q="SELECT * FROM parking_records WHERE (?='' OR lower(plate) LIKE ? OR lower(owner) LIKE ? OR lower(spot) LIKE ?) ORDER BY CASE status WHEN 'PARKED' THEN 0 ELSE 1 END, entry_time DESC";
        try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){String f=filter==null?"":filter.trim().toLowerCase();p.setString(1,f);p.setString(2,"%"+f+"%");p.setString(3,"%"+f+"%");p.setString(4,"%"+f+"%");try(ResultSet rs=p.executeQuery()){List<ParkingRecord> out=new ArrayList<>();while(rs.next())out.add(map(rs));return out;}}
    }
    public Optional<ParkingRecord> findActiveByPlate(String plate)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT * FROM parking_records WHERE plate=? AND status='PARKED'")){p.setString(1,plate);try(ResultSet r=p.executeQuery()){return r.next()?Optional.of(map(r)):Optional.empty();}}}
    public void insert(ParkingRecord x)throws SQLException{String q="INSERT INTO parking_records(plate,owner,spot,entry_time,status,fee) VALUES(?,?,?,?,'PARKED',0)";try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){p.setString(1,x.getPlate());p.setString(2,x.getOwner());p.setString(3,x.getSpot());p.setString(4,x.getEntryTime().toString());p.executeUpdate();}}
    public void checkout(long id,LocalDateTime time,double fee)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("UPDATE parking_records SET exit_time=?,status='COMPLETED',fee=? WHERE id=? AND status='PARKED'")){p.setString(1,time.toString());p.setDouble(2,fee);p.setLong(3,id);if(p.executeUpdate()!=1)throw new SQLException("Parking session is no longer active.");}}
    public void delete(long id)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("DELETE FROM parking_records WHERE id=?")){p.setLong(1,id);p.executeUpdate();}}
    public String setting(String key,String fallback)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("SELECT setting_value FROM app_settings WHERE setting_key=?")){p.setString(1,key);try(ResultSet r=p.executeQuery()){return r.next()?r.getString(1):fallback;}}}
    public void saveSetting(String key,String value)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement("INSERT INTO app_settings(setting_key,setting_value) VALUES(?,?) ON CONFLICT(setting_key) DO UPDATE SET setting_value=excluded.setting_value")){p.setString(1,key);p.setString(2,value);p.executeUpdate();}}
    public int countActive()throws SQLException{try(Connection c=db.connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT count(*) FROM parking_records WHERE status='PARKED'")){return r.next()?r.getInt(1):0;}}
    public double revenue()throws SQLException{try(Connection c=db.connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT coalesce(sum(fee),0) FROM parking_records WHERE status='COMPLETED' AND date(exit_time)=date('now','localtime')")){return r.next()?r.getDouble(1):0;}}
}