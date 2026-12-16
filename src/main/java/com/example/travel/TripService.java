package com.example.travel;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TripService {

    private final List<Trip> trips = new ArrayList<>(List.of(
            new Trip(1, "Goa", 15000),
            new Trip(2, "Pune", 20000),
            new Trip(3, "Mumbai", 90000)));

    public List<Trip> getTrips() {
        return trips;
    }

    public List<Trip> search(String destination, Double maxPrice) {
        return trips.stream()
                .filter(t -> t.getDestination().equalsIgnoreCase(destination))
                .filter(t -> maxPrice == null || t.getPrice() <= maxPrice)
                .toList();
    }

    public Trip getTrip(int id) {
        for (Trip t : trips) {
            if (t.getId() == id) {
                return t;
            }
        }
        throw new TripNotFoundException(id);
    }

    public Trip addTrip(Trip trip) {
        if (trips.contains(trip)) {
            throw new DuplicateTripException(trip.getId());
        }
        trips.add(trip);
        return trip;
    }

    public void removeTrip(int id) {
        trips.remove(getTrip(id));
    }
}
