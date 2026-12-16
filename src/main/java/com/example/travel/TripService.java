package com.example.travel;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    public List<Trip> getTrips() {
        return tripRepository.findAll();
    }

    public List<Trip> search(String destination, Double maxPrice) {
        if (maxPrice == null) {
            return tripRepository.findByDestinationIgnoreCase(destination);
        }
        return tripRepository.findByDestinationIgnoreCaseAndPriceLessThanEqual(destination, maxPrice);
    }

    public Trip getTrip(int id) {
        return tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException(id));
    }

    public Trip addTrip(Trip trip) {
        if (tripRepository.existsById(trip.getId())) {
            throw new DuplicateTripException(trip.getId());
        }
        return tripRepository.save(trip);
    }

    public void removeTrip(int id) {
        tripRepository.delete(getTrip(id));
    }
}
