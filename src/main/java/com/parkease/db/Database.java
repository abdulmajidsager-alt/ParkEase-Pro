package com.parkease.db;
import java.nio.file.*;
import java.sql.*;
public final class Database {
 private static final String URL;
 static { try {Path d=Path.of(System.getProperty("user.home"),".parkease");Files.createDirectories(d);URL="jdbc:sqlite:"+d.resolve("parkease.db");}catch(Exception e){throw new ExceptionInInitializerError(e);} }
 private Database(){}
 public static Connection getConnection() throws SQLException {Connection c=DriverManager.getConnection(URL);try(Statement s=c.createStatement()){s.execute("PRAGMA foreign_keys=ON");s.execute("PRAGMA busy_timeout=5000");}return c;}
 public static void initialize() throws SQLException {
  try(Connection c=getConnection();Statement s=c.createStatement()){
   s.execute("CREATE TABLE IF NOT EXISTS parking_records(id INTEGER PRIMARY KEY AUTOINCREMENT,plate TEXT NOT NULL,owner TEXT NOT NULL,space_id TEXT NOT NULL,check_in TEXT NOT NULL,check_out TEXT,fee REAL NOT NULL DEFAULT 0,status TEXT NOT NULL DEFAULT 'PARKED')");
   s.execute("CREATE INDEX IF NOT EXISTS idx_plate ON parking_records(plate)");
   s.execute("CREATE INDEX IF NOT EXISTS idx_owner ON parking_records(owner)");
   s.execute("CREATE UNIQUE INDEX IF NOT EXISTS uq_active_space ON parking_records(space_id) WHERE status='PARKED'");
   s.execute("CREATE TABLE IF NOT EXISTS app_settings(setting_key TEXT PRIMARY KEY,setting_value TEXT NOT NULL)");
   s.execute("INSERT OR IGNORE INTO app_settings VALUES('capacity','20')");
   s.execute("INSERT OR IGNORE INTO app_settings VALUES('hourly_rate','2.0')");
  }
 }
}
