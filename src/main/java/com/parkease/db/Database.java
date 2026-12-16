package com.parkease.db;

import com.parkease.util.AppLogger;
import java.nio.file.*;
import java.sql.*;

public class Database {
    private final String url;
    public Database() { this(Path.of(System.getProperty("user.home"), ".parkease", "parkease.db")); }
    public Database(Path file) { this.url = "jdbc:sqlite:" + file.toAbsolutePath(); }
    public Connection connect() throws SQLException { Connection c=DriverManager.getConnection(url); try(Statement s=c.createStatement()){s.execute("PRAGMA foreign_keys=ON");s.execute("PRAGMA busy_timeout=5000");} return c; }
    public void initialize() throws SQLException {
        try(Connection c=connect(); Statement s=c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS parking_records (id INTEGER PRIMARY KEY AUTOINCREMENT, plate TEXT NOT NULL, owner TEXT NOT NULL, spot TEXT NOT NULL, entry_time TEXT NOT NULL, exit_time TEXT, status TEXT NOT NULL CHECK(status IN ('PARKED','COMPLETED')), fee REAL NOT NULL DEFAULT 0)");
            s.executeUpdate("CREATE UNIQUE INDEX IF NOT EXISTS ux_active_spot ON parking_records(spot) WHERE status='PARKED'");
            s.executeUpdate("CREATE UNIQUE INDEX IF NOT EXISTS ux_active_plate ON parking_records(plate) WHERE status='PARKED'");
            s.executeUpdate("CREATE INDEX IF NOT EXISTS ix_plate ON parking_records(plate)");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS app_settings (setting_key TEXT PRIMARY KEY, setting_value TEXT NOT NULL)");
            s.executeUpdate("INSERT OR IGNORE INTO app_settings(setting_key,setting_value) VALUES('capacity','20'),('hourly_rate','2.00'),('currency','USD')");
            AppLogger.info("Database initialized");
        }
    }
}