package com.ridesystem.model;

import com.ridesystem.exceptions.InvalidRatingException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a driver in the ride-sharing system.
 * Extends Person — inherits identity, notification, and profile contract.
 */
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Driver extends Person {

    private double  rating;
    private boolean available;
    private double  earnings;
    private int     currentRideID;
    private int     totalRides;
    private final   String vehicleNumber;

    // ── Inner class: immutable ride record ───────────────
    private static class RideRecord {
        final int    rideID, riderID;
        final double fare, rating;
        final String timestamp;

        RideRecord(int rideID, double fare, int riderID, double rating) {
            this.rideID    = rideID;
            this.fare      = fare;
            this.riderID   = riderID;
            this.rating    = rating;
            this.timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        }
    }

    private final List<RideRecord> rideHistory = new ArrayList<>();

    // ── Constructor ───────────────────────────────────────
    public Driver(int id, String name, String vehicleNumber) {
        super(id, name);
        this.vehicleNumber = vehicleNumber;
        this.rating        = 0.0;
        this.available     = true;
        this.earnings      = 0.0;
        this.currentRideID = 0;
        this.totalRides    = 0;
    }

    // ── Ride lifecycle ────────────────────────────────────
    public void acceptRide(int rideID) {
        available     = false;
        currentRideID = rideID;
        totalRides++;
    }

    public void endRide(double fare, double newRating) throws InvalidRatingException {
        if (newRating < 0.0 || newRating > 5.0) throw new InvalidRatingException(newRating);
        updateRating(newRating);
        earnings     += fare;
        available     = true;
        currentRideID = 0;
    }

    private void updateRating(double newRating) {
        rating = ((rating * (totalRides - 1)) + newRating) / totalRides;
    }

    // ── Dynamic Method Dispatch ───────────────────────────
    @Override
    public void displayProfile() {
        System.out.println("\n\u250c\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2510");
        System.out.println("\u2502        DRIVER PROFILE         \u2502");
        System.out.println("\u251c\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2524");
        System.out.printf("\u2502 ID       : %-19d \u2502%n", id);
        System.out.printf("\u2502 Name     : %-19s \u2502%n", name);
        System.out.printf("\u2502 Vehicle  : %-19s \u2502%n", vehicleNumber);
        System.out.printf("\u2502 Rating   : %-19s \u2502%n", String.format("%.2f \u2605", rating));
        System.out.printf("\u2502 Earnings : \u20b9%-18.2f \u2502%n", earnings);
        System.out.printf("\u2502 Rides    : %-19d \u2502%n", totalRides);
        System.out.printf("\u2502 Status   : %-19s \u2502%n", available ? "\u2714 Available" : "\u2718 On Ride");
        System.out.printf("\u2502 Joined   : %-19s \u2502%n", joinDate);
        System.out.println("\u2514\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2518");
    }

    // ── History ───────────────────────────────────────────
    public void addRideHistory(int rideID, double fare, int riderID, double rating) {
        rideHistory.add(new RideRecord(rideID, fare, riderID, rating));
    }

    public void showRideHistory() {
        System.out.println("\n\u2554\u2550\u2550 Ride History \u2014 Driver: " + name + " \u2550\u2550\u2557");
        if (rideHistory.isEmpty()) {
            System.out.println("  No rides yet.");
            return;
        }
        for (RideRecord r : rideHistory)
            System.out.printf("  Ride#%-3d \u2502 Fare:\u20b9%-8.2f \u2502 Rider ID:%-4d \u2502 Rating:%.1f\u2605 \u2502 %s%n",
                    r.rideID, r.fare, r.riderID, r.rating, r.timestamp);
        System.out.println("\u255a" + "\u2550".repeat(70) + "\u255d");
    }

    // ── Getters / Setters ─────────────────────────────────
    public void    setAvailable(boolean s) { available = s; }
    public void    toggleAvailability()    { available = !available; }
    public boolean isAvailable()           { return available; }
    public int     getCurrentRideID()      { return currentRideID; }
    public double  getRating()             { return rating; }
    public String  getVehicleNumber()      { return vehicleNumber; }
    public double  getEarnings()           { return earnings; }
    
    @JsonIgnore
    public List<RideRecord> getRideHistory() { return rideHistory; }
}
