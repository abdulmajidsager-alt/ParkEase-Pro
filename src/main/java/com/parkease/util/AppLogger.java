package com.parkease.util;

import java.io.IOException;import java.nio.file.*;import java.util.logging.*;
public final class AppLogger {
 private static final Logger LOG=Logger.getLogger("ParkEase");
 static {try{Path dir=Path.of(System.getProperty("user.home"),".parkease");Files.createDirectories(dir);FileHandler h=new FileHandler(dir.resolve("parkease-%g.log").toString(),2_000_000,3,true);h.setFormatter(new SimpleFormatter());LOG.addHandler(h);LOG.setUseParentHandlers(true);}catch(IOException e){LOG.log(Level.WARNING,"Could not configure file logging",e);}}
 private AppLogger(){} public static void info(String m){LOG.info(m);}public static void error(String m,Throwable t){LOG.log(Level.SEVERE,m,t);}
}