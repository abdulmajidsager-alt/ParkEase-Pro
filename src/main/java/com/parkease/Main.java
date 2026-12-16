package com.parkease;

import com.parkease.db.Database;
import com.parkease.repository.ParkingRepository;
import com.parkease.service.ParkingService;
import com.parkease.ui.ParkingFrame;
import com.parkease.util.AppLogger;
import javax.swing.*;
import java.awt.*;

public final class Main {
    private Main() {}
    public static void main(String[] args) {
        AppLogger.info("Starting ParkEase Pro");
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            Database database = new Database();
            database.initialize();
            ParkingService service = new ParkingService(new ParkingRepository(database));
            SwingUtilities.invokeLater(() -> {
                ParkingFrame frame = new ParkingFrame(service);
                frame.setVisible(true);
            });
        } catch (Exception ex) {
            AppLogger.error("Application startup failed", ex);
            JOptionPane.showMessageDialog(null, "Could not start ParkEase Pro: " + ex.getMessage(), "Startup error", JOptionPane.ERROR_MESSAGE);
        }
    }
}