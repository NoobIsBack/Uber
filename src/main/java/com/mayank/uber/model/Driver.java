package com.mayank.uber.model;

public class Driver {

    private String id;
    private String name;

    private Location location;

    private boolean isAvailable = true;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Driver(String id, String name, Location location, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.isAvailable = isAvailable;
    }
}
