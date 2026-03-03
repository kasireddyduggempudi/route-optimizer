package com.delivery.route_optimizer.strategy;
import com.delivery.route_optimizer.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BruteForceRouteStrategyTest {

    private final BruteForceRouteStrategy strategy =
            new BruteForceRouteStrategy();

    @Test
    void shouldOptimizeTwoOrders() {

        DeliveryExecutive exec = createExecutive();

        List<Order> orders = List.of(
                createOrder("O1", 5,
                        12.936, 77.610,
                        12.930, 77.630),
                createOrder("O2", 10,
                        12.940, 77.620,
                        12.945, 77.640)
        );

        RoutePlan plan = strategy.optimize(exec, orders);

        assertNotNull(plan);
        assertTrue(plan.getTotalTimeMinutes() > 0);
        assertEquals(4, plan.getRoute().size());
    }

    private DeliveryExecutive createExecutive() {
        return new DeliveryExecutive("A1",
                new Location("Start", 12.9352, 77.6245,
                        LocationType.DELIVERY_EXECUTIVE));
    }

    private Order createOrder(String id,
                              int prepTime,
                              double rLat, double rLng,
                              double cLat, double cLng) {

        Order order = new Order();
        order.setOrderId(id);
        order.setPreparationTimeMinutes(prepTime);
        order.setRestaurant(
                new Location("R_" + id, rLat, rLng,
                        LocationType.RESTAURANT));
        order.setCustomer(
                new Location("C_" + id, cLat, cLng,
                        LocationType.CUSTOMER));

        return order;
    }
}
