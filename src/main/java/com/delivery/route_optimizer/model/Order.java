package com.delivery.route_optimizer.model;

public class Order {

    private String orderId;
    private Location restaurant;
    private Location customer;
    private int preparationTimeMinutes;

    public Order() {}

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Location getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Location restaurant) {
        this.restaurant = restaurant;
    }

    public Location getCustomer() {
        return customer;
    }

    public void setCustomer(Location customer) {
        this.customer = customer;
    }

    public int getPreparationTimeMinutes() {
        return preparationTimeMinutes;
    }

    public void setPreparationTimeMinutes(int preparationTimeMinutes) {
        this.preparationTimeMinutes = preparationTimeMinutes;
    }
}
