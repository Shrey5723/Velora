package com.ridesystem.exceptions;

/** Thrown when a ride is requested but the driver pool is empty. */
public class NoDriverAvailableException extends RideException {
    public NoDriverAvailableException() {
        super("No drivers are currently available. Please try again later.");
    }
}
