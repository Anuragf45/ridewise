package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {

    @Override
    public Optional<Driver> matchDriver(Ride ride, List<Driver> availableDrivers) {
        return availableDrivers.stream()
                .min(Comparator.comparingInt(Driver::getTotalRidesCompleted));
    }
}
