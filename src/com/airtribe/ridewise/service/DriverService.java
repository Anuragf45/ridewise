package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DriverService {
    private final List<Driver> drivers = new ArrayList<>();

    public Driver registerDriver(String name, double locationX, double locationY) {
        Driver driver = new Driver(IdGenerator.generateDriverId(), name, locationX, locationY);
        drivers.add(driver);
        System.out.println("[DriverService] Registered: " + driver);
        return driver;
    }

    public Optional<Driver> findById(String driverId) {
        return drivers.stream().filter(d -> d.getDriverId().equals(driverId)).findFirst();
    }

    public List<Driver> getAvailableDrivers() {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Driver> getAllDrivers() {
        return Collections.unmodifiableList(drivers);
    }
}
