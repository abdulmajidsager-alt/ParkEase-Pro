package com.parkease.service;
import com.parkease.repository.ParkingRepository;import com.parkease.model.ParkingRecord;import com.parkease.util.*;
import java.sql.SQLException;import java.time.*;import java.time.temporal.ChronoUnit;import java.util.*;
public class ParkingService {
 private final ParkingRepository repo;public ParkingService(ParkingRepository r){repo=r;}
 /**
  * Registers a vehicle after validating its details and checking the facility capacity.
  * The database's partial unique index remains the final protection against concurrent
  * attempts to occupy the same space.
  */
 public long checkIn(String p,String o,String s)throws SQLException{
  p=Validation.plate(p);o=Validation.owner(o);s=Validation.space(s);
  if(repo.activeAt(s).isPresent())throw new IllegalArgumentException("Parking space is already occupied.");
  if(repo.active().size()>=capacity())throw new IllegalArgumentException("The parking facility is full.");
  long id=repo.insert(p,o,s);AppLogger.info("Check-in "+p+" at "+s);return id;
 }
 /** Completes an active parking session and calculates a minimum one-hour fee. */
 public double checkOut(long id)throws SQLException{ParkingRecord r=repo.activeById(id).orElseThrow(()->new IllegalArgumentException("Active record not found."));long mins=Math.max(1,ChronoUnit.MINUTES.between(r.getCheckIn(),LocalDateTime.now()));long hours=Math.max(1,(long)Math.ceil(mins/60.0));double fee=hours*repo.setting("hourly_rate",2);repo.finish(id,fee);AppLogger.info("Check-out "+r.getPlate()+" fee "+fee);return fee;}
 public List<ParkingRecord> search(String s)throws SQLException{return repo.search(s);}public List<ParkingRecord> active()throws SQLException{return repo.active();}
 public int capacity()throws SQLException{return (int)repo.setting("capacity",20);}public double rate()throws SQLException{return repo.setting("hourly_rate",2);}
 public void saveSettings(int c,double r)throws SQLException{if(c<1||c>500)throw new IllegalArgumentException("Capacity must be 1–500.");if(!Double.isFinite(r)||r<=0)throw new IllegalArgumentException("Rate must be positive.");if(repo.active().size()>c)throw new IllegalArgumentException("Capacity is below current occupancy.");repo.settings(c,r);}
 public double todayRevenue()throws SQLException{return repo.revenueToday();}public Map<String,Double> week()throws SQLException{return repo.week();}
 public void delete(long id)throws SQLException{repo.delete(id);}
}
