package com.airtribe.ridewise.model;

public class Rider {
    private final String riderId;
    private final String name;
    private double locationX;
    private double locationY;

    public Rider(String riderId, String name, double locationX, double locationY) {
        this.riderId = riderId;
        this.name = name;
        this.locationX = locationX;
        this.locationY = locationY;
    }

    public String getRiderId() { return riderId; }
    public String getName() { return name; }
    public double getLocationX() { return locationX; }
    public double getLocationY() { return locationY; }

    public void setLocation(double x, double y) {
        this.locationX = x;
        this.locationY = y;
    }

    @Override
    public String toString() {
        return String.format("Rider[id=%s, name=%s, loc=(%.1f,%.1f)]", riderId, name, locationX, locationY);
    }
}
