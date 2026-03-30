package com.ridesystem.interfaces;

/**
 * Contract for any fare-calculation strategy.
 * Implemented by StandardFare and PremiumFare (Strategy Pattern).
 */
public interface Billable {
    double calculateFare(double distanceKm);
    String getFareBreakdown(double distanceKm);
}
