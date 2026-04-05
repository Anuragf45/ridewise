package com.airtribe.ridewise.model;

public class FareReceipt {
    private final String rideId;
    private final double distanceKm;
    private final double baseFare;
    private final double totalFare;
    private final String fareType;

    public FareReceipt(String rideId, double distanceKm, double baseFare, double totalFare, String fareType) {
        this.rideId = rideId;
        this.distanceKm = distanceKm;
        this.baseFare = baseFare;
        this.totalFare = totalFare;
        this.fareType = fareType;
    }

    public String getRideId() { return rideId; }
    public double getDistanceKm() { return distanceKm; }
    public double getBaseFare() { return baseFare; }
    public double getTotalFare() { return totalFare; }
    public String getFareType() { return fareType; }

    @Override
    public String toString() {
        return String.format(
            "=== Fare Receipt ===%n" +
            "Ride ID    : %s%n" +
            "Distance   : %.2f km%n" +
            "Fare Type  : %s%n" +
            "Base Fare  : ₹%.2f%n" +
            "Total Fare : ₹%.2f%n" +
            "===================",
            rideId, distanceKm, fareType, baseFare, totalFare);
    }
}
