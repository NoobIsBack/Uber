package com.mayank.uber.service;

import com.mayank.uber.model.Driver;
import com.mayank.uber.model.Passenger;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class BookingService {

    private int NEAREST_DISTANCE = 10;

    @Autowired
    private DriverService driverService;

    public Driver getNearestDriver(Passenger passenger) {
        List<Driver> listOfDrivers = driverService.getNearestDrivers(passenger.getLocation(), NEAREST_DISTANCE);
        boolean didPassengerGotDriver = false;
        Driver foundDriver = null;
        for (Driver driver:  listOfDrivers) {
            boolean isAccepted = driverService.sendAndReceiveNotificationFromDriver(driver);

            if(isAccepted) {
                didPassengerGotDriver = true;
                foundDriver = driver;
                break;
            }
        }
        return foundDriver;
    }

    public boolean bookACab(Passenger passenger) {
        return true;
    }

}
