package com.delivery.route_optimizer.service.factory;

import com.delivery.route_optimizer.model.Order;
import com.delivery.route_optimizer.strategy.OptimizationType;
import com.delivery.route_optimizer.strategy.RouteOptimizationStrategy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class RouteStrategyFactory {

    private final Map<OptimizationType, RouteOptimizationStrategy> strategies;

    public RouteStrategyFactory(List<RouteOptimizationStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        RouteOptimizationStrategy::getType,
                        Function.identity()
                ));
    }

    public RouteOptimizationStrategy getStrategy(List<Order> orders) {

        OptimizationType type = selectStrategy(orders);

        return strategies.get(type);
    }

    public RouteOptimizationStrategy getStrategy(OptimizationType type) {
        return strategies.get(type);
    }

    private OptimizationType selectStrategy(List<Order> orders) {
        return orders.size() <= 6
                ? OptimizationType.BRUTE_FORCE
                : OptimizationType.GREEDY;
    }
}
