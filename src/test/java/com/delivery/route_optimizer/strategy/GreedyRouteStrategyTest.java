package com.delivery.route_optimizer.strategy;
import com.delivery.route_optimizer.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GreedyRouteStrategyTest {

    private final GreedyRouteStrategy strategy =
            new GreedyRouteStrategy();

    @Test
    void shouldHandleMultipleOrders() {

        DeliveryExecutive exec = new DeliveryExecutive("A1",
                new Location("Start", 12.9352, 77.6245,
                        LocationType.DELIVERY_EXECUTIVE));

        List<Order> orders = List.of(
                createOrder("O1", 5),
                createOrder("O2", 15),
                createOrder("O3", 10)
        );

        RoutePlan plan = strategy.optimize(exec, orders);

        assertNotNull(plan);
        assertEquals(6, plan.getRoute().size());
        assertTrue(plan.getTotalTimeMinutes() > 0);
    }

    private Order createOrder(String id, int prep) {
        Order order = new Order();
        order.setOrderId(id);
        order.setPreparationTimeMinutes(prep);
        order.setRestaurant(
                new Location("R_" + id,
                        12.93 + Math.random() * 0.01,
                        77.62 + Math.random() * 0.01,
                        LocationType.RESTAURANT));
        order.setCustomer(
                new Location("C_" + id,
                        12.94 + Math.random() * 0.01,
                        77.63 + Math.random() * 0.01,
                        LocationType.CUSTOMER));
        return order;
    }
}
