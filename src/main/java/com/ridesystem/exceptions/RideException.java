package com.ridesystem.exceptions;

/**
 * Base checked exception for all ride-system errors.
 * All custom exceptions extend this class.
 */
public class RideException extends Exception {
    public RideException(String message) {
        super(message);
    }
}
