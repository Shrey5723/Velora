package com.ridesystem;

import com.ridesystem.exceptions.DuplicateIDException;
import com.ridesystem.model.Driver;
import com.ridesystem.model.PremiumRider;
import com.ridesystem.model.Rider;
import com.ridesystem.service.RideSystem;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RideSharingApp {

    public static void main(String[] args) {
        SpringApplication.run(RideSharingApp.class, args);
    }

    @Bean
    public RideSystem rideSystem() {
        return new RideSystem();
    }

    @Bean
    public CommandLineRunner initData(RideSystem rideSystem) {
        return args -> {
            System.out.println("Initializing Mock Data for Web Preview...");
            try {
                // Register mock drivers
                rideSystem.addDriver(new Driver(101, "Ananya", "KA-01-1234"));
                rideSystem.addDriver(new Driver(102, "Rahul", "KA-05-9876"));
                rideSystem.addDriver(new Driver(103, "Vikram", "MH-12-4567"));

                // Register mock riders
                rideSystem.addRider(new PremiumRider(201, "Sanjay", 1201));
                rideSystem.addRider(new Rider(202, "Priya"));

            } catch (DuplicateIDException e) {
                System.out.println("Mock data already initialized.");
            }
        };
    }
}
