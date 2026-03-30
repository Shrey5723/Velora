package com.ridesystem.exceptions;

/** Thrown when a driver or rider lookup by ID returns no result. */
public class EntityNotFoundException extends RideException {
    public EntityNotFoundException(String role, int id) {
        super(role + " with ID " + id + " not found in the system.");
    }
}
