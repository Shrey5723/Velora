package com.ridesystem.interfaces;

/**
 * Any entity that can receive in-app notifications.
 * Implemented by Person (and therefore all subclasses).
 */
public interface Notifiable {
    void sendNotification(String message);
}
