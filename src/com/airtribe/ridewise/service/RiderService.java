package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class RiderService {
    private final List<Rider> riders = new ArrayList<>();

    public Rider registerRider(String name, double locationX, double locationY) {
        Rider rider = new Rider(IdGenerator.generateRiderId(), name, locationX, locationY);
        riders.add(rider);
        System.out.println("[RiderService] Registered: " + rider);
        return rider;
    }

    public Optional<Rider> findById(String riderId) {
        return riders.stream().filter(r -> r.getRiderId().equals(riderId)).findFirst();
    }

    public List<Rider> getAllRiders() {
        return Collections.unmodifiableList(riders);
    }
}
