package com.parkease.service;

import java.time.Duration;
import java.time.LocalDateTime;

/** Calculates parking charges using started billable hours and a one-hour minimum. */
public final class FeeCalculator {
    private FeeCalculator() {}
    public static double calculate(LocalDateTime entry, LocalDateTime exit, double hourlyRate) {
        if (entry == null || exit == null || exit.isBefore(entry)) throw new IllegalArgumentException("Invalid parking interval.");
        if (!Double.isFinite(hourlyRate) || hourlyRate < 0) throw new IllegalArgumentException("Hourly rate must be a non-negative finite number.");
        long minutes = Math.max(1, Duration.between(entry, exit).toMinutes());
        long hours = Math.max(1, (long) Math.ceil(minutes / 60.0));
        return Math.round(hours * hourlyRate * 100.0) / 100.0;
    }
}
