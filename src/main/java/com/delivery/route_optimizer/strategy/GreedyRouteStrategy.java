package com.delivery.route_optimizer.strategy;

import com.delivery.route_optimizer.model.DeliveryExecutive;
import com.delivery.route_optimizer.model.Location;
import com.delivery.route_optimizer.model.Order;
import com.delivery.route_optimizer.model.RoutePlan;
import com.delivery.route_optimizer.util.HaversineUtil;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class GreedyRouteStrategy implements RouteOptimizationStrategy {

    @Override
    public OptimizationType getType() {
        return OptimizationType.GREEDY;
    }

    @Override
    public RoutePlan optimize(DeliveryExecutive executive, List<Order> orders) {

        Location current = executive.getCurrentLocation();
        double currentTime = 0;
        List<Location> route = new ArrayList<>();
        Set<Order> pending = new HashSet<>(orders);

        while (!pending.isEmpty()) {

            Location finalCurrent = current;
            Order next = pending.stream()
                    .min(Comparator.comparingDouble(o ->
                            HaversineUtil.travelTimeMinutes(finalCurrent,
                                    o.getRestaurant())))
                    .orElseThrow();

            Location restaurant = next.getRestaurant();
            double travel = HaversineUtil.travelTimeMinutes(current, restaurant);
            currentTime += travel;

            currentTime = Math.max(currentTime,
                    next.getPreparationTimeMinutes());

            route.add(restaurant);

            Location customer = next.getCustomer();
            currentTime += HaversineUtil.travelTimeMinutes(restaurant, customer);
            route.add(customer);

            current = customer;
            pending.remove(next);
        }

        return new RoutePlan(route, currentTime);
    }
}
