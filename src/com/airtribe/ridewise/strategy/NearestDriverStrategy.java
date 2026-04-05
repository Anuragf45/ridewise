package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Optional<Driver> matchDriver(Ride ride, List<Driver> availableDrivers) {
        return availableDrivers.stream()
                .min(Comparator.comparingDouble(driver -> distanceTo(driver, ride)));
    }

    private double distanceTo(Driver driver, Ride ride) {
        double dx = driver.getLocationX() - ride.getPickupX();
        double dy = driver.getLocationY() - ride.getPickupY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}
