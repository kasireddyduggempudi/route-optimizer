package com.delivery.route_optimizer.service;

import com.delivery.route_optimizer.model.DeliveryExecutive;
import com.delivery.route_optimizer.model.Order;
import com.delivery.route_optimizer.model.RoutePlan;
import com.delivery.route_optimizer.service.factory.RouteStrategyFactory;
import com.delivery.route_optimizer.strategy.OptimizationType;
import com.delivery.route_optimizer.strategy.RouteOptimizationStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteService {

    private final RouteStrategyFactory factory;

    public RouteService(RouteStrategyFactory factory) {
        this.factory = factory;
    }

    public RoutePlan optimize(DeliveryExecutive executive,
                              List<Order> orders) {
        RouteOptimizationStrategy strategy;
        if (orders.size() <= 6) {
            strategy = factory.getStrategy(OptimizationType.BRUTE_FORCE);
        }else {
            strategy = factory.getStrategy(OptimizationType.GREEDY);
        }

        return strategy.optimize(executive, orders);
    }
}
