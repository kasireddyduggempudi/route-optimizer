package com.delivery.route_optimizer.model;

public class DeliveryExecutive {

    private String id;
    private Location currentLocation;

    public DeliveryExecutive() {}

    public DeliveryExecutive(String a1, Location start) {
        this.id = a1;
        this.currentLocation = start;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }
}