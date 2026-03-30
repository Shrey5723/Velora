package com.ridesystem.exceptions;

/**
 * Thrown when a rider's wallet balance is less than the ride fare.
 * Carries the shortfall amount for a helpful error message.
 */
public class InsufficientBalanceException extends RideException {

    private final double required;
    private final double available;

    public InsufficientBalanceException(double required, double available) {
        super(String.format(
            "Insufficient balance. Required: \u20b9%.2f | Available: \u20b9%.2f",
            required, available));
        this.required  = required;
        this.available = available;
    }

    public double getShortfall() { return required - available; }
}
