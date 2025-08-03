package com.mayank.uber.model;

import org.springframework.cglib.core.Local;

public class Trip {
    private String id;
    private int fare;
    private Driver driver;
    private Passenger passenger;

    private Location startLocation;
    private Location endLocation;

    public Trip(String id, int fare, Driver driver, Passenger passenger, Location startLocation, Location endLocation) {
        this.id = id;
        this.fare = fare;
        this.driver = driver;
        this.passenger = passenger;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
    }
}
