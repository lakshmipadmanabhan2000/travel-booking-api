package com.example.travel;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping("/trips")
    public List<Trip> getTrips() {
        return tripService.getTrips();
    }

    @GetMapping("/trips/search")
    public List<Trip> searchTrips(@RequestParam String destination,
                                  @RequestParam(required = false) Double maxPrice) {
        return tripService.search(destination, maxPrice);
    }

    @GetMapping("/trips/{id}")
    public Trip getTrip(@PathVariable int id) {
        return tripService.getTrip(id);
    }

    @PostMapping("/trips")
    @ResponseStatus(HttpStatus.CREATED)
    public Trip addTrip(@RequestBody Trip trip) {
        return tripService.addTrip(trip);
    }

    @DeleteMapping("/trips/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeTrip(@PathVariable int id) {
        tripService.removeTrip(id);
    }
}
