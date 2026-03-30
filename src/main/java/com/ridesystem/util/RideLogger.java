package com.ridesystem.util;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * File-handling utility — appends every completed ride to rides_log.txt
 * and supports reading the log back to the console.
 *
 * Demonstrates: FileWriter, BufferedWriter, FileReader, BufferedReader.
 */
public class RideLogger {

    private static final String LOG_FILE = "logs/rides_log.txt";

    /** Appends one ride record to the persistent log file. */
    public static void log(int rideID, String riderName, String driverName,
                           double fare, double rating, String rideType) {

        String timestamp = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        String line = String.format(
            "[%s] RideID=%-3d | Rider=%-14s | Driver=%-14s | Type=%-9s | Fare=\u20b9%-8.2f | Rating=%.1f\u2605%n",
            timestamp, rideID, riderName, driverName, rideType, fare, rating);

        // Ensure logs directory exists
        new File("logs").mkdirs();

        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(line);
        } catch (IOException e) {
            System.out.println("  [Logger] Warning: could not write log \u2014 " + e.getMessage());
        }
    }

    /** Reads and prints the full log file to the console. */
    public static void printLog() {
        File f = new File(LOG_FILE);
        if (!f.exists()) {
            System.out.println("  No ride log file found yet. Complete a ride first.");
            return;
        }
        System.out.println("\n\u2554\u2550\u2550 PERSISTED RIDE LOG (" + LOG_FILE + ") \u2550\u2550\u2557");
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println("  " + line);
        } catch (IOException e) {
            System.out.println("  [Logger] Could not read log: " + e.getMessage());
        }
        System.out.println("\u255a" + "\u2550".repeat(60) + "\u255d");
    }
}
