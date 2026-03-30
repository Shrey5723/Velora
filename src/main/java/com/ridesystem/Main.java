package com.ridesystem;

import com.ridesystem.exceptions.*;
import com.ridesystem.model.Driver;
import com.ridesystem.model.PremiumRider;
import com.ridesystem.model.Rider;
import com.ridesystem.service.RideSystem;
import com.ridesystem.thread.RideTracker;
import com.ridesystem.util.RideLogger;

import java.util.Scanner;

/**
 * Entry point for the Ride Sharing System.
 *
 * Starts the background RideTracker daemon thread, then runs
 * the interactive menu loop. All exceptions are caught here
 * with specific, user-friendly messages.
 *
 * Compile:
 *   javac -d out src/com/ridesystem/**\/*.java src/com/ridesystem/*.java
 *
 * Run:
 *   java -cp out com.ridesystem.Main
 */
public class Main {

    public static void main(String[] args) {

        RideSystem system  = new RideSystem();
        Scanner    scanner = new Scanner(System.in);

        // ── MULTITHREADING: daemon background monitor ─────
        RideTracker tracker      = new RideTracker(system.activeRideCount);
        Thread      trackerThread = new Thread(tracker, "RideTracker-Thread");
        trackerThread.setDaemon(true);   // JVM can exit even if this thread is still sleeping
        trackerThread.start();

        // ── Welcome banner ────────────────────────────────
        System.out.println("\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557");
        System.out.println("\u2551        \uD83D\uDE97  RIDE SHARING SYSTEM  v2.0           \u2551");
        System.out.println("\u2551   Java OOP \u2022 Packages \u2022 Threads \u2022 File I/O   \u2551");
        System.out.println("\u255a\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255d");

        while (true) {
            System.out.println("\n\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501  MAIN MENU  \u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
            System.out.println("  1.  Add Driver");
            System.out.println("  2.  Add Standard Rider");
            System.out.println("  3.  Add Premium Rider \u2605");
            System.out.println("  4.  Add Funds to Rider");
            System.out.println("  5.  Book Ride");
            System.out.println("  6.  Complete Ride");
            System.out.println("  7.  View Rider Profile");
            System.out.println("  8.  View Driver Profile");
            System.out.println("  9.  All Rides Summary");
            System.out.println("  10. Rider Ride History");
            System.out.println("  11. Driver Ride History");
            System.out.println("  12. View Persisted Log File");
            System.out.println("  13. Exit");
            System.out.println("\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501");
            System.out.print("  Enter choice: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("  \u2718 Invalid input. Please enter a number (1-13).");
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {

                    case 1 -> {
                        System.out.print("  Driver ID      : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("  Driver Name    : ");
                        String name = scanner.nextLine();
                        System.out.print("  Vehicle Number : ");
                        String veh = scanner.nextLine();
                        system.addDriver(new Driver(id, name, veh));
                    }

                    case 2 -> {
                        System.out.print("  Rider ID   : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("  Rider Name : ");
                        String name = scanner.nextLine();
                        system.addRider(new Rider(id, name));
                    }

                    case 3 -> {
                        System.out.print("  Rider ID       : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        System.out.print("  Rider Name     : ");
                        String name = scanner.nextLine();
                        System.out.print("  Membership ID  : ");
                        int mid = scanner.nextInt(); scanner.nextLine();
                        // Stored as Rider reference — dynamic dispatch in action
                        system.addRider(new PremiumRider(id, name, mid));
                    }

                    case 4 -> {
                        System.out.print("  Rider ID : ");
                        int id = scanner.nextInt();
                        System.out.print("  Amount (\u20b9) : ");
                        double amt = scanner.nextDouble(); scanner.nextLine();
                        Rider r = system.findRiderByID(id);
                        r.addFunds(amt);
                        System.out.printf("  \u2714 Wallet updated. New balance: \u20b9%.2f%n", r.getWalletBalance());
                    }

                    case 5 -> {
                        System.out.print("  Rider ID           : ");
                        int id = scanner.nextInt();
                        System.out.print("  Distance (km)      : ");
                        double dist = scanner.nextDouble(); scanner.nextLine();
                        System.out.print("  Ride Type (standard / premium) : ");
                        String type = scanner.nextLine().trim();
                        system.bookRide(id, dist, type);
                    }

                    case 6 -> {
                        System.out.print("  Rider ID               : ");
                        int id = scanner.nextInt();
                        System.out.print("  Rating for driver (0-5): ");
                        double rating = scanner.nextDouble(); scanner.nextLine();
                        system.completeRide(id, rating);
                    }

                    case 7 -> {
                        System.out.print("  Rider ID : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        // Dynamic dispatch — calls PremiumRider.displayProfile() if applicable
                        system.findRiderByID(id).displayProfile();
                    }

                    case 8 -> {
                        System.out.print("  Driver ID : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        system.findDriverByID(id).displayProfile();
                    }

                    case 9  -> system.showAllRidesSummary();

                    case 10 -> {
                        System.out.print("  Rider ID : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        system.findRiderByID(id).showRideHistory();
                    }

                    case 11 -> {
                        System.out.print("  Driver ID : ");
                        int id = scanner.nextInt(); scanner.nextLine();
                        system.findDriverByID(id).showRideHistory();
                    }

                    case 12 -> RideLogger.printLog();

                    case 13 -> {
                        tracker.stop();
                        trackerThread.interrupt();
                        System.out.println("\n  Thank you for using Ride Sharing System. Goodbye! \uD83D\uDE97");
                        scanner.close();
                        System.exit(0);
                    }

                    default -> System.out.println("  \u2718 Invalid choice. Please choose between 1 and 13.");
                }

            // ── Exception Handling — each type caught and reported distinctly ──
            } catch (InsufficientBalanceException e) {
                System.out.println("  \u2718 Payment Error    : " + e.getMessage());
                System.out.printf ("  \u2192 Top up \u20b9%.2f to proceed.%n", e.getShortfall());
            } catch (DuplicateIDException e) {
                System.out.println("  \u2718 Registration Error : " + e.getMessage());
            } catch (NoDriverAvailableException e) {
                System.out.println("  \u2718 Dispatch Error  : " + e.getMessage());
            } catch (ActiveRideException e) {
                System.out.println("  \u2718 Booking Error   : " + e.getMessage());
            } catch (InvalidRatingException e) {
                System.out.println("  \u2718 Rating Error    : " + e.getMessage());
            } catch (EntityNotFoundException e) {
                System.out.println("  \u2718 Not Found       : " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("  \u2718 Input Error     : " + e.getMessage());
            } catch (RideException e) {
                System.out.println("  \u2718 System Error    : " + e.getMessage());
            }
        }
    }
}
