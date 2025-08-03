package com.mayank.uber.service;

import com.mayank.uber.model.Driver;
import com.mayank.uber.model.Passenger;
import com.mayank.uber.model.Trip;

import java.util.List;

public class TripService {


    public List<Trip> getAllTrips() {

    }

    public Trip endTrip(Passenger startPassenger, Passenger endPassenger, Driver driver){
        int tripFare = calculateFare(startPassenger, endPassenger);
        Trip trip = new Trip("1", tripFare, driver, endPassenger, startPassenger.getLocation(), endPassenger.getLocation());

        return trip;
    }

    private int calculateFare(Passenger startPassenger, Passenger endPassenger) {
        return 10;
    }

}
