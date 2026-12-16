package com.example.travel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Trip implements Comparable<Trip> {
    @Id
    private int id;
    private String destination;
    private double price;

    protected Trip() {}

    public Trip(int id, String destination, double price) {
        this.id = id;
        this.destination = destination;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public int compareTo(Trip o) {
        int byPrice = Double.compare(price, o.price);
        return byPrice != 0 ? byPrice : Integer.compare(id, o.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return id == ((Trip) obj).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Trip [id=" + id + ", destination=" + destination + ", price=" + price + "]";
    }
}
