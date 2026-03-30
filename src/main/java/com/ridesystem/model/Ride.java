package com.ridesystem.model;

/**
 * State and details of a single trip, encapsulating its lifecycle.
 */
public class Ride {

    private final int rideId;
    private final Rider rider;
    private Driver driver; // Assigned when accepted
    private final double distance;
    private final String rideType;
    private final double fare;
    private RideStatus status;

    public Ride(int rideId, Rider rider, double distance, String rideType, double fare) {
        this.rideId = rideId;
        this.rider = rider;
        this.driver = null; // Unassigned initially
        this.distance = distance;
        this.rideType = rideType;
        this.fare = fare;
        this.status = RideStatus.REQUESTED;
    }

    public synchronized void setDriver(Driver driver) {
        this.driver = driver;
    }

    public synchronized void setStatus(RideStatus status) {
        this.status = status;
    }

    // ── Getters ──
    public int getRideId() { return rideId; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public double getDistance() { return distance; }
    public String getRideType() { return rideType; }
    public double getFare() { return fare; }
    public synchronized RideStatus getStatus() { return status; }
}
