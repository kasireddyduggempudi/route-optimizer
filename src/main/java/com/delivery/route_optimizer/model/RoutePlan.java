package com.delivery.route_optimizer.model;

import java.util.List;

public class RoutePlan {

    private List<Location> route;
    private double totalTimeMinutes;

    public RoutePlan(List<Location> route, double totalTimeMinutes) {
        this.route = route;
        this.totalTimeMinutes = totalTimeMinutes;
    }

    public List<Location> getRoute() {
        return route;
    }

    public void setRoute(List<Location> route) {
        this.route = route;
    }

    public double getTotalTimeMinutes() {
        return totalTimeMinutes;
    }

    public void setTotalTimeMinutes(double totalTimeMinutes) {
        this.totalTimeMinutes = totalTimeMinutes;
    }
}
