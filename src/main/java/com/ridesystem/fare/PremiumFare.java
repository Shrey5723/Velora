package com.ridesystem.fare;

import com.ridesystem.interfaces.Billable;

/**
 * Premium fare calculation: higher base + per-km + 1.5× surge multiplier.
 * Implements Billable — selected at runtime when ride type is "premium".
 */
public class PremiumFare implements Billable {

    private static final double BASE   = 30.0;
    private static final double PER_KM = 15.0;
    private static final double SURGE  = 1.5;

    @Override
    public double calculateFare(double km) {
        return (BASE + (PER_KM * km)) * SURGE;
    }

    @Override
    public String getFareBreakdown(double km) {
        return String.format("Premium: (\u20b9%.2f + \u20b9%.2f \u00d7 %.2f km) \u00d7 %.1f surge = \u20b9%.2f",
                BASE, PER_KM, km, SURGE, calculateFare(km));
    }
}
