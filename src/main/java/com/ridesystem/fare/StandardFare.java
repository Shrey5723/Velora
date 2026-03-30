package com.ridesystem.fare;

import com.ridesystem.interfaces.Billable;

/**
 * Standard fare calculation: flat base + per-km rate.
 * Implements Billable — selected at runtime when ride type is "standard".
 */
public class StandardFare implements Billable {

    private static final double BASE   = 20.0;
    private static final double PER_KM = 9.0;

    @Override
    public double calculateFare(double km) {
        return BASE + (PER_KM * km);
    }

    @Override
    public String getFareBreakdown(double km) {
        return String.format("Base \u20b9%.2f + (\u20b9%.2f \u00d7 %.2f km) = \u20b9%.2f",
                BASE, PER_KM, km, calculateFare(km));
    }
}
