package com.ridesystem.interfaces;

/**
 * Any entity that can display its own profile.
 * Enables Dynamic Method Dispatch across Driver, Rider, PremiumRider.
 */
public interface Profileable {
    void displayProfile();
}
