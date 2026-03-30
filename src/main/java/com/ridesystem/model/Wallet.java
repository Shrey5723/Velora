package com.ridesystem.model;

import com.ridesystem.exceptions.InsufficientBalanceException;

/**
 * Encapsulates the financial transactions of a Rider.
 */
public class Wallet {
    private double balance;

    public Wallet() {
        this.balance = 0.0;
    }

    public synchronized void addMoney(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        balance += amount;
    }

    public synchronized void deduct(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        if (balance < amount) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance -= amount;
    }

    public synchronized double getBalance() {
        return balance;
    }
}
