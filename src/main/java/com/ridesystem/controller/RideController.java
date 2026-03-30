package com.ridesystem.controller;

import com.ridesystem.exceptions.DuplicateIDException;
import com.ridesystem.exceptions.RideException;
import com.ridesystem.model.Driver;
import com.ridesystem.model.PremiumRider;
import com.ridesystem.model.Rider;
import com.ridesystem.service.RideSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RideController {

    private final RideSystem rideSystem;

    @Autowired
    public RideController(RideSystem rideSystem) {
        this.rideSystem = rideSystem;
    }

    @GetMapping("/system/data")
    public ResponseEntity<Map<String, Object>> getSystemData() {
        Map<String, Object> data = new HashMap<>();
        data.put("drivers", rideSystem.getDrivers());
        data.put("riders", rideSystem.getRiders());
        data.put("pendingRides", rideSystem.getPendingRides());
        data.put("activeRides", rideSystem.getActiveRides());
        return ResponseEntity.ok(data);
    }

    @PostMapping("/register/driver")
    public ResponseEntity<?> registerDriver(@RequestBody Map<String, String> payload) {
        try {
            int id = Integer.parseInt(payload.get("id"));
            String name = payload.get("name");
            String vehicleNumber = payload.get("vehicleNumber");
            
            Driver d = new Driver(id, name, vehicleNumber);
            rideSystem.addDriver(d);
            return ResponseEntity.ok(Map.of("message", "Driver registered successfully!"));
        } catch (DuplicateIDException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid input data."));
        }
    }

    @PostMapping("/register/rider")
    public ResponseEntity<?> registerRider(@RequestBody Map<String, String> payload) {
        try {
            int id = Integer.parseInt(payload.get("id"));
            String name = payload.get("name");
            boolean isPremium = Boolean.parseBoolean(payload.get("isPremium"));
            
            Rider r = isPremium ? new PremiumRider(id, name, id + 1000) : new Rider(id, name);
            rideSystem.addRider(r);
            return ResponseEntity.ok(Map.of("message", "Rider registered successfully!"));
        } catch (DuplicateIDException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid input data."));
        }
    }

    @PostMapping("/rider/fund")
    public ResponseEntity<?> addFunds(@RequestBody Map<String, String> payload) {
        try {
            int riderId = Integer.parseInt(payload.get("riderId"));
            double amount = Double.parseDouble(payload.get("amount"));
            Rider rider = rideSystem.findRiderByID(riderId);
            rider.addFunds(amount);
            return ResponseEntity.ok(Map.of("message", "Added \u20b9" + amount + " to wallet. New Balance: \u20b9" + rider.getWalletBalance()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/driver/toggle")
    public ResponseEntity<?> toggleAvailability(@RequestBody Map<String, String> payload) {
        try {
            int driverId = Integer.parseInt(payload.get("driverId"));
            Driver driver = rideSystem.findDriverByID(driverId);
            driver.toggleAvailability();
            return ResponseEntity.ok(Map.of("message", "Driver is now " + (driver.isAvailable() ? "Online" : "Offline")));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/ride/request")
    public ResponseEntity<?> requestRide(@RequestBody Map<String, String> payload) {
        try {
            int riderId = Integer.parseInt(payload.get("riderId"));
            double distance = Double.parseDouble(payload.get("distance"));
            String rideType = payload.get("rideType");
            
            var newRide = rideSystem.requestRide(riderId, distance, rideType);
            return ResponseEntity.ok(Map.of("message", "Ride request created successfully!", "rideId", newRide.getRideId()));
        } catch (RideException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Error requesting ride: " + e.getMessage()));
        }
    }

    @PostMapping("/ride/cancel")
    public ResponseEntity<?> cancelRide(@RequestBody Map<String, String> payload) {
        try {
            int rideId = Integer.parseInt(payload.get("rideId"));
            rideSystem.cancelRide(rideId);
            return ResponseEntity.ok(Map.of("message", "Ride cancelled successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/ride/accept")
    public ResponseEntity<?> acceptRide(@RequestBody Map<String, String> payload) {
        try {
            int driverId = Integer.parseInt(payload.get("driverId"));
            int rideId   = Integer.parseInt(payload.get("rideId"));
            rideSystem.acceptRide(driverId, rideId);
            return ResponseEntity.ok(Map.of("message", "Ride accepted successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/ride/start")
    public ResponseEntity<?> startRide(@RequestBody Map<String, String> payload) {
        try {
            int rideId = Integer.parseInt(payload.get("rideId"));
            rideSystem.startRide(rideId);
            return ResponseEntity.ok(Map.of("message", "Ride started successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/ride/complete")
    public ResponseEntity<?> completeRide(@RequestBody Map<String, String> payload) {
        try {
            int rideId = Integer.parseInt(payload.get("rideId"));
            double rating = Double.parseDouble(payload.get("rating"));
            rideSystem.completeRideGranular(rideId, rating);
            return ResponseEntity.ok(Map.of("message", "Ride completed successfully!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Error completing ride: " + e.getMessage()));
        }
    }
}
