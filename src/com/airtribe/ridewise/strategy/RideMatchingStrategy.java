package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;

import java.util.List;
import java.util.Optional;

public interface RideMatchingStrategy {
    Optional<Driver> matchDriver(Ride ride, List<Driver> availableDrivers);
}
