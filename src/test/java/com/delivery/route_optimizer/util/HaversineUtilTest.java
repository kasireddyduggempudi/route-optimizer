package com.delivery.route_optimizer.util;
import com.delivery.route_optimizer.model.Location;
import com.delivery.route_optimizer.model.LocationType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HaversineUtilTest {

    @Test
    void shouldReturnZeroWhenSameLocation() {

        Location a = new Location("A", 12.9352, 77.6245,
                LocationType.RESTAURANT);

        double time = HaversineUtil.travelTimeMinutes(a, a);

        assertEquals(0.0, time, 0.001);
    }

    @Test
    void shouldCalculatePositiveTravelTime() {

        Location a = new Location("A", 12.9352, 77.6245,
                LocationType.RESTAURANT);

        Location b = new Location("B", 12.9365, 77.6100,
                LocationType.CUSTOMER);

        double time = HaversineUtil.travelTimeMinutes(a, b);

        assertTrue(time > 0);
    }

    @Test
    void shouldCalculateAccurateTravelTime() {

        Location koramangala = new Location(
                "KORA", 12.9352, 77.6245,
                LocationType.RESTAURANT);

        Location indiranagar = new Location(
                "INDIRA", 12.9716, 77.6412,
                LocationType.CUSTOMER);

        double time = HaversineUtil.travelTimeMinutes(
                koramangala, indiranagar);

        // Expected ≈ 13 minutes (with tolerance)
        assertEquals(13.0, time, 1.0);
    }
}
