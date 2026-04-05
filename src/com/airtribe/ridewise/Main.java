package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      Welcome to RideWise System        ");
        System.out.println("========================================\n");

        // --- Setup Services ---
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();

        // RideService uses Composition: strategies are injected
        RideService rideService = new RideService(
                driverService,
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );

        // --- Register Riders ---
        System.out.println(">>> Registering Riders...");
        Rider alice = riderService.registerRider("Alice", 0, 0);
        Rider bob = riderService.registerRider("Bob", 10, 10);

        // --- Register Drivers ---
        System.out.println("\n>>> Registering Drivers...");
        driverService.registerDriver("Ravi", 1, 1);      // near Alice
        driverService.registerDriver("Suresh", 8, 8);    // near Bob
        driverService.registerDriver("Priya", 5, 5);     // middle

        // --- Scenario 1: Nearest Driver Strategy + Default Fare ---
        System.out.println("\n========================================");
        System.out.println("  Scenario 1: Nearest Driver + Default Fare");
        System.out.println("========================================");
        Ride ride1 = rideService.bookRide(alice, 0, 0, 6, 8); // distance = 10 km
        rideService.startRide(ride1.getRideId());
        rideService.completeRide(ride1.getRideId());

        // --- Scenario 2: Switch to LeastActive Strategy + PeakHour Fare ---
        System.out.println("\n========================================");
        System.out.println("  Scenario 2: Least Active + Peak Hour Fare");
        System.out.println("========================================");
        rideService.setMatchingStrategy(new LeastActiveDriverStrategy());
        rideService.setFareStrategy(new PeakHourFareStrategy());

        Ride ride2 = rideService.bookRide(bob, 10, 10, 10, 20); // distance = 10 km
        rideService.startRide(ride2.getRideId());
        rideService.completeRide(ride2.getRideId());

        // --- Scenario 3: Ride Cancellation ---
        System.out.println("\n========================================");
        System.out.println("  Scenario 3: Book and Cancel Ride");
        System.out.println("========================================");
        rideService.setMatchingStrategy(new NearestDriverStrategy());
        rideService.setFareStrategy(new DefaultFareStrategy());

        Rider charlie = riderService.registerRider("Charlie", 2, 2);
        Ride ride3 = rideService.bookRide(charlie, 2, 2, 8, 6);
        rideService.cancelRide(ride3.getRideId());

        // --- Scenario 4: No Driver Available ---
        System.out.println("\n========================================");
        System.out.println("  Scenario 4: No Drivers Available");
        System.out.println("========================================");
        // Book rides to exhaust all 3 drivers
        Rider dave = riderService.registerRider("Dave", 0, 0);
        Rider eve = riderService.registerRider("Eve", 0, 0);
        Rider frank = riderService.registerRider("Frank", 0, 0);
        Rider grace = riderService.registerRider("Grace", 0, 0);

        Ride r4 = rideService.bookRide(dave, 0, 0, 1, 1);
        Ride r5 = rideService.bookRide(eve, 0, 0, 2, 2);

        try {
            // 3 drivers already taken; this should throw
            rideService.bookRide(grace, 0, 0, 3, 3);
        } catch (NoDriverAvailableException e) {
            System.out.println("[Main] Caught expected exception: " + e.getMessage());
        }

        // Complete pending rides
        rideService.startRide(r4.getRideId());
        rideService.completeRide(r4.getRideId());
        rideService.startRide(r5.getRideId());
        rideService.completeRide(r5.getRideId());

        // --- Summary ---
        System.out.println("\n========================================");
        System.out.println("         All Rides Summary");
        System.out.println("========================================");
        rideService.printAllRides();

        System.out.println("\n>>> Driver Stats:");
        driverService.getAllDrivers().forEach(System.out::println);

        System.out.println("\n========================================");
        System.out.println("         RideWise Demo Complete         ");
        System.out.println("========================================");
    }
}
