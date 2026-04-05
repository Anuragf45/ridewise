package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.*;

public class RideService {
    // Composition over inheritance: strategies injected, not inherited
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;

    private final DriverService driverService;
    private final Map<String, Ride> rides = new HashMap<>();

    public RideService(DriverService driverService,
                       RideMatchingStrategy matchingStrategy,
                       FareStrategy fareStrategy) {
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    // Strategies can be swapped at runtime (Open/Closed Principle)
    public void setMatchingStrategy(RideMatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
        System.out.println("[RideService] Matching strategy changed to: " + matchingStrategy.getClass().getSimpleName());
    }

    public void setFareStrategy(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
        System.out.println("[RideService] Fare strategy changed to: " + fareStrategy.getClass().getSimpleName());
    }

    public Ride bookRide(Rider rider, double pickupX, double pickupY, double dropX, double dropY) {
        String rideId = IdGenerator.generateRideId();
        Ride ride = new Ride(rideId, rider, pickupX, pickupY, dropX, dropY);
        rides.put(rideId, ride);

        System.out.println("\n[RideService] Booking ride for " + rider.getName() + " | " + ride);

        List<Driver> available = driverService.getAvailableDrivers();
        if (available.isEmpty()) {
            ride.cancelRide();
            throw new NoDriverAvailableException("No drivers available for ride: " + rideId);
        }

        Driver matched = matchingStrategy.matchDriver(ride, available)
                .orElseThrow(() -> new NoDriverAvailableException("Strategy could not match a driver for: " + rideId));

        matched.setAvailable(false);
        ride.assignDriver(matched);
        System.out.println("[RideService] Driver assigned: " + matched.getName() + " → " + rideId);

        return ride;
    }

    public void startRide(String rideId) {
        Ride ride = getRideOrThrow(rideId);
        if (ride.getStatus() != RideStatus.DRIVER_ASSIGNED) {
            throw new IllegalStateException("Cannot start ride " + rideId + " in state: " + ride.getStatus());
        }
        ride.startRide();
        System.out.println("[RideService] Ride started: " + rideId);
    }

    public FareReceipt completeRide(String rideId) {
        Ride ride = getRideOrThrow(rideId);
        if (ride.getStatus() != RideStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot complete ride " + rideId + " in state: " + ride.getStatus());
        }

        FareReceipt receipt = fareStrategy.calculateFare(ride);
        ride.completeRide(receipt);

        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driver.incrementRidesCompleted();

        System.out.println("[RideService] Ride completed: " + rideId);
        System.out.println(receipt);
        return receipt;
    }

    public void cancelRide(String rideId) {
        Ride ride = getRideOrThrow(rideId);
        if (ride.getStatus() == RideStatus.COMPLETED || ride.getStatus() == RideStatus.CANCELLED) {
            throw new IllegalStateException("Cannot cancel ride in state: " + ride.getStatus());
        }
        Driver driver = ride.getDriver();
        if (driver != null) {
            driver.setAvailable(true);
        }
        ride.cancelRide();
        System.out.println("[RideService] Ride cancelled: " + rideId);
    }

    public Ride getRide(String rideId) {
        return rides.get(rideId);
    }

    private Ride getRideOrThrow(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new IllegalArgumentException("Ride not found: " + rideId);
        return ride;
    }

    public void printAllRides() {
        if (rides.isEmpty()) {
            System.out.println("[RideService] No rides in the system.");
            return;
        }
        System.out.println("\n--- All Rides ---");
        rides.values().forEach(System.out::println);
        System.out.println("-----------------");
    }
}
