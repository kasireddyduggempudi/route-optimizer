package com.delivery.route_optimizer.strategy;

import com.delivery.route_optimizer.model.DeliveryExecutive;
import com.delivery.route_optimizer.model.Order;
import com.delivery.route_optimizer.model.RoutePlan;

import java.util.List;

public interface RouteOptimizationStrategy {

    OptimizationType getType();
    RoutePlan optimize(DeliveryExecutive executive, List<Order> orders);
}
