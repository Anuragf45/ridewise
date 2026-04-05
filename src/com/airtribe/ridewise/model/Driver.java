package com.airtribe.ridewise.model;

public class Driver {
    private final String driverId;
    private final String name;
    private double locationX;
    private double locationY;
    private boolean available;
    private int totalRidesCompleted;

    public Driver(String driverId, String name, double locationX, double locationY) {
        this.driverId = driverId;
        this.name = name;
        this.locationX = locationX;
        this.locationY = locationY;
        this.available = true;
        this.totalRidesCompleted = 0;
    }

    public String getDriverId() { return driverId; }
    public String getName() { return name; }
    public double getLocationX() { return locationX; }
    public double getLocationY() { return locationY; }
    public boolean isAvailable() { return available; }
    public int getTotalRidesCompleted() { return totalRidesCompleted; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setLocation(double x, double y) {
        this.locationX = x;
        this.locationY = y;
    }

    public void incrementRidesCompleted() { this.totalRidesCompleted++; }

    @Override
    public String toString() {
        return String.format("Driver[id=%s, name=%s, loc=(%.1f,%.1f), available=%s, rides=%d]",
                driverId, name, locationX, locationY, available, totalRidesCompleted);
    }
}
