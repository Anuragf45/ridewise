package com.airtribe.ridewise.model;

public class Ride {
    private final String rideId;
    private final Rider rider;
    private Driver driver;
    private final double pickupX;
    private final double pickupY;
    private final double dropX;
    private final double dropY;
    private RideStatus status;
    private FareReceipt fareReceipt; // Composition: Ride owns FareReceipt

    public Ride(String rideId, Rider rider, double pickupX, double pickupY, double dropX, double dropY) {
        this.rideId = rideId;
        this.rider = rider;
        this.pickupX = pickupX;
        this.pickupY = pickupY;
        this.dropX = dropX;
        this.dropY = dropY;
        this.status = RideStatus.REQUESTED;
    }

    public String getRideId() { return rideId; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public double getPickupX() { return pickupX; }
    public double getPickupY() { return pickupY; }
    public double getDropX() { return dropX; }
    public double getDropY() { return dropY; }
    public RideStatus getStatus() { return status; }
    public FareReceipt getFareReceipt() { return fareReceipt; }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.DRIVER_ASSIGNED;
    }

    public void startRide() {
        this.status = RideStatus.IN_PROGRESS;
    }

    public void completeRide(FareReceipt receipt) {
        this.fareReceipt = receipt;
        this.status = RideStatus.COMPLETED;
    }

    public void cancelRide() {
        this.status = RideStatus.CANCELLED;
    }

    public double calculateDistance() {
        double dx = dropX - pickupX;
        double dy = dropY - pickupY;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return String.format("Ride[id=%s, rider=%s, driver=%s, status=%s]",
                rideId, rider.getName(),
                driver != null ? driver.getName() : "UNASSIGNED",
                status);
    }
}
