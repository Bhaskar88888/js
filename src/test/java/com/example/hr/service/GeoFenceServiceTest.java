package com.example.hr.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GeoFenceServiceTest {

    @Test
    void haversineDistanceShouldBeNearZeroForSamePoint() {
        double distance = GeoFenceService.haversineMeters(28.6139, 77.2090, 28.6139, 77.2090);
        assertTrue(distance < 0.1);
    }

    @Test
    void haversineDistanceShouldIncreaseForFarPoint() {
        double distance = GeoFenceService.haversineMeters(28.6139, 77.2090, 28.6201, 77.2150);
        assertTrue(distance > 500);
    }
}
