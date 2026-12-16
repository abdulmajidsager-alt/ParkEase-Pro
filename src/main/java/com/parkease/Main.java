package com.parkease;
import com.parkease.db.Database;
import com.parkease.repository.ParkingRepository;
import com.parkease.service.ParkingService;
import com.parkease.ui.ParkingFrame;
import com.parkease.util.AppLogger;
import javax.swing.*;
public final class Main {
 private Main(){}
 public static void main(String[] args){
  AppLogger.init();
  try { Database.initialize(); ParkingService service=new ParkingService(new ParkingRepository());
   SwingUtilities.invokeLater(()->new ParkingFrame(service).setVisible(true));
  } catch(Exception e){AppLogger.error("Startup failed",e);JOptionPane.showMessageDialog(null,e.getMessage(),"Startup error",JOptionPane.ERROR_MESSAGE);}
 }
}
