package com.delivery.route_optimizer.dto;

import com.delivery.route_optimizer.model.DeliveryExecutive;
import com.delivery.route_optimizer.model.Order;

import java.util.List;

public class RouteRequest {

    private DeliveryExecutive executive;
    private List<Order> orders;

    public RouteRequest() {}

    public DeliveryExecutive getExecutive() {
        return executive;
    }

    public void setExecutive(DeliveryExecutive executive) {
        this.executive = executive;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
