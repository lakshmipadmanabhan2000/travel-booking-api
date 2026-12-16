package com.example.travel;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<Trip, Integer> {

    List<Trip> findByDestinationIgnoreCase(String destination);

    List<Trip> findByDestinationIgnoreCaseAndPriceLessThanEqual(String destination, double maxPrice);
}
