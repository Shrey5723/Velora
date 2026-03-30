package com.ridesystem.model;

/**
 * Premium rider with 5% cashback on every completed ride.
 *
 * Demonstrates multi-level inheritance:
 *   Person  →  Rider  →  PremiumRider
 *
 * Overrides finishRide() and displayProfile() — both resolved via
 * Dynamic Method Dispatch when accessed through a Rider reference.
 */
public class PremiumRider extends Rider {

    private final int    membershipID;
    private double       cashbackEarned = 0.0;
    private static final double CASHBACK_RATE = 0.05; // 5 %

    // ── Constructor ───────────────────────────────────────
    public PremiumRider(int id, String name, int membershipID) {
        super(id, name);
        this.membershipID = membershipID;
    }

    /**
     * Override finishRide() to credit 5% cashback before delegating to super.
     * Dynamic dispatch — called instead of Rider.finishRide() at runtime.
     */
    @Override
    public void finishRide(int driverID) {
        double cashback = currentFare * CASHBACK_RATE;
        cashbackEarned += cashback;
        wallet.addMoney(cashback);
        super.finishRide(driverID);
        sendNotification(String.format(
            "Cashback \u20b9%.2f credited! Total cashback earned: \u20b9%.2f",
            cashback, cashbackEarned));
    }

    /**
     * Override displayProfile() to append premium-specific details.
     * Dynamic dispatch — called instead of Rider.displayProfile() at runtime.
     */
    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.printf("  \u2605 Membership ID : %-6d  |  Total Cashback: \u20b9%.2f%n",
                membershipID, cashbackEarned);
    }

    @Override
    protected String getRiderType() { return "Premium \u2605"; }
}
