package com.ridesystem.exceptions;

/** Thrown when a rider tries to book a second ride while one is already active. */
public class ActiveRideException extends RideException {
    public ActiveRideException(String riderName) {
        super(riderName + " already has an active ride in progress.");
    }
}
