package com.delivery.route_optimizer.strategy;

import com.delivery.route_optimizer.model.DeliveryExecutive;
import com.delivery.route_optimizer.model.Location;
import com.delivery.route_optimizer.model.Order;
import com.delivery.route_optimizer.model.RoutePlan;
import com.delivery.route_optimizer.util.HaversineUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class BruteForceRouteStrategy implements RouteOptimizationStrategy {

    @Override
    public OptimizationType getType() {
        return OptimizationType.BRUTE_FORCE;
    }
    @Override
    public RoutePlan optimize(DeliveryExecutive executive, List<Order> orders) {

        List<Order> mutableOrders = new ArrayList<>(orders);
        List<List<Order>> permutations = new ArrayList<>();
        boolean[] visited = new boolean[orders.size()];
        permute(mutableOrders, new ArrayList<>(), visited, permutations);

        double minTime = Double.MAX_VALUE;
        List<Location> bestRoute = null;

        for (List<Order> perm : permutations) {

            Location current = executive.getCurrentLocation();
            double time = 0;
            List<Location> route = new ArrayList<>();

            for (Order order : perm) {

                Location restaurant = order.getRestaurant();
                time += HaversineUtil.travelTimeMinutes(current, restaurant);
                time = Math.max(time, order.getPreparationTimeMinutes());
                route.add(restaurant);

                Location customer = order.getCustomer();
                time += HaversineUtil.travelTimeMinutes(restaurant, customer);
                route.add(customer);

                current = customer;
            }

            if (time < minTime) {
                minTime = time;
                bestRoute = route;
            }
        }

        return new RoutePlan(bestRoute, minTime);
    }

    private void permute(List<Order> orders,
                         List<Order> current,
                         boolean[] used,
                         List<List<Order>> result) {

        if (current.size() == orders.size()) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < orders.size(); i++) {

            if (used[i]) continue;

            used[i] = true;
            current.add(orders.get(i));

            permute(orders, current, used, result);

            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}
