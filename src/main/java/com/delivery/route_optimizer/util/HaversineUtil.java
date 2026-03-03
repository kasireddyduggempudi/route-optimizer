package com.delivery.route_optimizer.util;

import com.delivery.route_optimizer.model.Location;

public final class HaversineUtil {

    private static final double EARTH_RADIUS_KM = 6371;
    private static final double AVG_SPEED_KMPH = 20;

    private HaversineUtil() {}

    public static double travelTimeMinutes(Location a, Location b) {
        double distance = haversine(a.getLatitude(), a.getLongitude(),
                b.getLatitude(), b.getLongitude());
        return (distance / AVG_SPEED_KMPH) * 60;
    }

    private static double haversine(double lat1, double lon1,
                                    double lat2, double lon2) {

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.asin(Math.sqrt(a));

        return EARTH_RADIUS_KM * c;
    }
}
