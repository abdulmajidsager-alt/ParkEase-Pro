package com.parkease.util;
import java.nio.file.*;
import java.util.logging.*;
public final class AppLogger {
 private static final Logger LOG=Logger.getLogger("ParkEase");
 private AppLogger(){}
 public static void init(){try{Path d=Path.of(System.getProperty("user.home"),".parkease","logs");Files.createDirectories(d);FileHandler h=new FileHandler(d.resolve("parkease-%g.log").toString(),1000000,3,true);h.setFormatter(new SimpleFormatter());LOG.addHandler(h);LOG.setUseParentHandlers(false);}catch(Exception e){System.err.println(e.getMessage());}LOG.setLevel(Level.INFO);}
 public static void info(String m){LOG.info(m);} public static void error(String m,Throwable t){LOG.log(Level.SEVERE,m,t);}
}
