package com.ridesystem.model;

import com.ridesystem.interfaces.Notifiable;
import com.ridesystem.interfaces.Profileable;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Abstract base class for all people in the system.
 *
 * Implements:
 *   Profileable — forces displayProfile() on every subclass (Dynamic Dispatch)
 *   Notifiable  — shared notification behaviour
 *
 * Extended by: Driver, Rider (and indirectly PremiumRider)
 */
public abstract class Person implements Profileable, Notifiable {

    protected final int    id;
    protected final String name;
    protected final String joinDate;

    protected Person(int id, String name) {
        this.id       = id;
        this.name     = name;
        this.joinDate = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date());
    }

    /** Resolved at runtime — each subclass provides its own implementation. */
    @Override
    public abstract void displayProfile();

    /** Shared notification output for all Person subclasses. */
    @Override
    public void sendNotification(String message) {
        System.out.println("  \u2709  [" + name + "]: " + message);
    }

    // ── Getters ──────────────────────────────────────────
    public int    getId()       { return id; }
    public String getName()     { return name; }
    public String getJoinDate() { return joinDate; }
}
