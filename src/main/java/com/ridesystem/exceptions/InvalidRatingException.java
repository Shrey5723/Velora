package com.ridesystem.exceptions;

/** Thrown when a user supplies a rating outside the 0.0–5.0 range. */
public class InvalidRatingException extends RideException {
    public InvalidRatingException(double rating) {
        super(String.format("Invalid rating %.1f \u2014 must be between 0.0 and 5.0.", rating));
    }
}
