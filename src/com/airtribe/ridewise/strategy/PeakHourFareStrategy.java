package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {
    private static final double BASE_FARE = 20.0;
    private static final double RATE_PER_KM = 10.0;
    private static final double PEAK_MULTIPLIER = 1.5;

    @Override
    public FareReceipt calculateFare(Ride ride) {
        double distance = ride.calculateDistance();
        double baseFare = BASE_FARE;
        double totalFare = (baseFare + (distance * RATE_PER_KM)) * PEAK_MULTIPLIER;
        return new FareReceipt(ride.getRideId(), distance, baseFare, totalFare, "PEAK_HOUR (1.5x)");
    }
}
