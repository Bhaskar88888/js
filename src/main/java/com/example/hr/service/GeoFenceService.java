package com.example.hr.service;

import com.example.hr.model.Location;
import com.example.hr.repo.LocationRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
public class GeoFenceService {
    private final LocationRepository locationRepository;

    @Value("${app.allowedRadiusMeters:150}")
    private double allowedRadiusMeters;

    public GeoFenceService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public GeoMatchResult validate(double latitude, double longitude) {
        return locationRepository.findAll().stream()
                .map(location -> new GeoMatchResult(location, haversineMeters(latitude, longitude, location.getLatitude(), location.getLongitude())))
                .min(Comparator.comparingDouble(GeoMatchResult::distanceMeters))
                .map(result -> new GeoMatchResult(result.location(), result.distanceMeters(), result.distanceMeters() <= allowedRadiusMeters))
                .orElse(new GeoMatchResult(null, Double.MAX_VALUE, false));
    }

    static double haversineMeters(double lat1, double lon1, double lat2, double lon2) {
        double r = 6371000.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return r * c;
    }

    public record GeoMatchResult(Location location, double distanceMeters, boolean valid) {
        public GeoMatchResult(Location location, double distanceMeters) {
            this(location, distanceMeters, false);
        }
    }
}
