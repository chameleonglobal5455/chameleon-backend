package com.chameleonglobal.chameleonsetcacheevent.service;

import org.springframework.stereotype.Component;

@Component
public class GeoCalculate {

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        // Approximate radius of the Earth in km
        double earthRadius = 6371.0;

        // Convert degrees to radians
        double lat1Rad = Math.toRadians(lat1);
        double lon1Rad = Math.toRadians(lon1);
        double lat2Rad = Math.toRadians(lat2);
        double lon2Rad = Math.toRadians(lon2);

        // Difference of coordinates
        double dlon = lon2Rad - lon1Rad;
        double dlat = lat2Rad - lat1Rad;

        // Haversine formula
        double a = Math.pow(Math.sin(dlat / 2), 2) + Math.cos(lat1Rad) * Math.cos(lat2Rad) * Math.pow(Math.sin(dlon / 2), 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        // Distance in km
        return earthRadius * c;
    }

}
