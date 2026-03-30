package com.ridesystem.thread;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Background daemon thread — prints a live active-ride count every 30 seconds.
 *
 * Demonstrates:
 *   Runnable interface implementation
 *   Thread lifecycle (start, sleep, interrupt, stop)
 *   AtomicInteger for thread-safe shared counter
 *   Daemon thread (does not block JVM exit)
 */
public class RideTracker implements Runnable {

    private final AtomicInteger activeCount;
    private volatile boolean    running = true;

    public RideTracker(AtomicInteger activeCount) {
        this.activeCount = activeCount;
    }

    /** Signals the tracker to stop on next wake cycle. */
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        System.out.println("  [RideTracker] Background monitor started (heartbeat: 30s).");
        while (running) {
            try {
                Thread.sleep(30_000);
                if (running) {
                    System.out.printf("%n  [RideTracker] \uD83D\uDCCA Active rides right now: %d%n",
                            activeCount.get());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("  [RideTracker] Monitor stopped.");
    }
}
