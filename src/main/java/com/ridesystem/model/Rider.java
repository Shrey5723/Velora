package com.ridesystem.model;

import com.ridesystem.exceptions.InsufficientBalanceException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a standard rider.
 * Extends Person — inherits identity, notification, and profile contract.
 * Extended by PremiumRider (multi-level inheritance).
 */
public class Rider extends Person {

    // ── Inner class: immutable ride record ───────────────
    private static class RideRecord {
        final int    rideID, driverID;
        final double fare;
        final String rideType, timestamp;

        RideRecord(int rideID, double fare, int driverID, String rideType) {
            this.rideID    = rideID;
            this.fare      = fare;
            this.driverID  = driverID;
            this.rideType  = rideType;
            this.timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        }
    }

    protected final Wallet wallet = new Wallet();
    private final List<RideRecord> rideHistory = new ArrayList<>();

    private int    currentRideID;
    private int    totalRides;
    private double totalSpent;
    protected double currentFare;
    protected String currentRideType = "Standard";

    // ── Constructor ───────────────────────────────────────
    public Rider(int id, String name) {
        super(id, name);
        this.currentRideID = 0;
        this.totalRides    = 0;
        this.totalSpent    = 0.0;
        this.currentFare   = 0.0;
    }

    // ── Wallet ────────────────────────────────────────────
    public void addFunds(double amount) {
        wallet.addMoney(amount);
        sendNotification(String.format("\u20b9%.2f added. New balance: \u20b9%.2f", amount, wallet.getBalance()));
    }

    // ── Ride lifecycle ────────────────────────────────────
    public void payFare(double amount) throws InsufficientBalanceException {
        wallet.deduct(amount);
    }

    public void initiateBooking(int rideID, double fare, String rideType)
            throws InsufficientBalanceException {
        // Reserve funds upon booking initiation or deduct right away? 
        // For backwards compatibility, Main.java expects booking fail if insufficient.
        // The real-world requirement: "Deduct fare only after ride completion", 
        // "Rider must have sufficient balance before booking".
        if (wallet.getBalance() < fare)
            throw new InsufficientBalanceException(fare, wallet.getBalance());
        
        currentRideID   = rideID;
        currentFare     = fare;
        currentRideType = rideType;
        // Notice we do NOT deduct here anymore: deduct happens in finishRide.
    }

    public void cancelBooking() {
        currentRideID = 0;
        currentFare = 0.0;
        currentRideType = "Standard";
    }

    public void finishRide(int driverID) {
        if (currentRideID == 0) return;
        rideHistory.add(new RideRecord(currentRideID, currentFare, driverID, currentRideType));
        totalRides++;
        totalSpent    += currentFare;
        currentRideID  = 0;
        currentFare    = 0.0;
    }

    // ── Dynamic Method Dispatch ───────────────────────────
    @Override
    public void displayProfile() {
        System.out.println("\n\u250c\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2510");
        System.out.println("\u2502         RIDER PROFILE         \u2502");
        System.out.println("\u251c\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2524");
        System.out.printf("\u2502 ID       : %-19d \u2502%n", id);
        System.out.printf("\u2502 Name     : %-19s \u2502%n", name);
        System.out.printf("\u2502 Type     : %-19s \u2502%n", getRiderType());
        System.out.printf("\u2502 Rides    : %-19d \u2502%n", totalRides);
        System.out.printf("\u2502 Spent    : \u20b9%-18.2f \u2502%n", totalSpent);
        System.out.printf("\u2502 Wallet   : \u20b9%-18.2f \u2502%n", wallet.getBalance());
        System.out.printf("\u2502 Joined   : %-19s \u2502%n", joinDate);
        System.out.println("\u2514\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2518");
    }

    /** Overridden by PremiumRider to show a different label. */
    protected String getRiderType() { return "Standard"; }

    // ── History ───────────────────────────────────────────
    public void showRideHistory() {
        System.out.println("\n\u2554\u2550\u2550 Ride History \u2014 " + name + " \u2550\u2550\u2557");
        if (rideHistory.isEmpty()) {
            System.out.println("  No rides yet.");
            return;
        }
        for (RideRecord r : rideHistory)
            System.out.printf("  Ride#%-3d \u2502 Fare:\u20b9%-8.2f \u2502 Driver ID:%-4d \u2502 Type:%-9s \u2502 %s%n",
                    r.rideID, r.fare, r.driverID, r.rideType, r.timestamp);
        System.out.println("\u255a" + "\u2550".repeat(70) + "\u255d");
    }

    // ── Getters ───────────────────────────────────────────
    public int    getCurrentRideID()   { return currentRideID; }
    public double getWalletBalance()   { return wallet.getBalance(); }
    public double getCurrentFare()     { return currentFare; }
    public String getCurrentRideType() { return currentRideType; }
}
