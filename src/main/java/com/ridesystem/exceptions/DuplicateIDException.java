package com.ridesystem.exceptions;

/** Thrown when a driver or rider with the same ID is registered twice. */
public class DuplicateIDException extends RideException {
    public DuplicateIDException(String role, int id) {
        super(role + " with ID " + id + " is already registered.");
    }
}
