package com.mayank.uber.service;

import com.mayank.uber.model.Driver;
import com.mayank.uber.model.Location;

import java.util.ArrayList;
import java.util.List;

public class DriverService {

    private List<Driver> getAllTheDrivers() {
        List<Driver> drivers = new ArrayList<>();
        Driver firstDriver = new Driver("1", "firstDriver", new Location(1,2), true);
        Driver secondDriver = new Driver("2", "secondDriver", new Location(2,3), true);
        Driver thirdDriver = new Driver("3", "thirdDriver", new Location(3,3), true);
        Driver fourthDriver = new Driver("4", "fourthDriver", new Location(4,3), true);
        Driver fifthDriver = new Driver("5", "fifthDriver", new Location(5,3), true);

        drivers.add(firstDriver);
        drivers.add(secondDriver);
        drivers.add(thirdDriver);
        drivers.add(fourthDriver);
        drivers.add(fifthDriver);
        return drivers;
    }

    public List<Driver> getNearestDrivers(Location location, int nearestDistance) {
        List<Driver> nearestDrivers = new ArrayList<>();
        List<Driver> allDrivers = getAllTheDrivers();
        for (Driver driver: allDrivers) {
            int distance = calculateDistance(driver.getLocation(), location);
            if (distance <= nearestDistance && driver.isAvailable()) {
                nearestDrivers.add(driver);
            }
        }
        return nearestDrivers;
    }

    public boolean sendAndReceiveNotificationFromDriver(Driver driver) {

        sendToAcceptBooking(driver);
        boolean didDriverAccepted = isBookingAcceptedByDriver(driver);
        return didDriverAccepted;
    }

    private int calculateDistance(Location driverLocation, Location passengerLocation) {
        return 2;
    }

    private void sendToAcceptBooking(Driver driver) {
        return;
    }

    private boolean isBookingAcceptedByDriver(Driver driver) {
        return true;
    }

}
