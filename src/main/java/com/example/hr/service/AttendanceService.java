package com.example.hr.service;

import com.example.hr.dto.PunchRequest;
import com.example.hr.model.*;
import com.example.hr.repo.AttendancePunchRepository;
import com.example.hr.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@Service
public class AttendanceService {
    private final AttendancePunchRepository attendancePunchRepository;
    private final UserRepository userRepository;
    private final GeoFenceService geoFenceService;

    public AttendanceService(AttendancePunchRepository attendancePunchRepository, UserRepository userRepository, GeoFenceService geoFenceService) {
        this.attendancePunchRepository = attendancePunchRepository;
        this.userRepository = userRepository;
        this.geoFenceService = geoFenceService;
    }

    public AttendancePunch punch(PunchRequest request, String ip) {
        User user = userRepository.findById(request.getUserId()).orElseThrow();
        Instant now = Instant.now();
        LocalDate today = LocalDate.now(ZoneOffset.UTC);
        Instant start = today.atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant end = today.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC).minusMillis(1);

        if (request.getPunchType() == PunchType.IN && attendancePunchRepository.existsByUserIdAndPunchTypeAndServerTimestampBetween(user.getId(), PunchType.IN, start, end)) {
            throw new IllegalStateException("Check-in already exists for today");
        }

        if (request.getPunchType() == PunchType.OUT && !attendancePunchRepository.existsByUserIdAndPunchTypeAndServerTimestampBetween(user.getId(), PunchType.IN, start, end)) {
            throw new IllegalStateException("Check-in is required before check-out");
        }

        GeoFenceService.GeoMatchResult match = geoFenceService.validate(request.getLatitude(), request.getLongitude());

        AttendancePunch punch = new AttendancePunch();
        punch.setUser(user);
        punch.setPunchType(request.getPunchType());
        punch.setServerTimestamp(now);
        punch.setLatitude(request.getLatitude());
        punch.setLongitude(request.getLongitude());
        punch.setAccuracyMeters(request.getAccuracyMeters());
        punch.setDistanceMeters(match.distanceMeters());
        punch.setMatchedLocation(match.location() != null ? match.location().getName() : null);
        punch.setSelfieUrl(request.getSelfieUrl());
        punch.setDeviceDetails(request.getDeviceDetails());
        punch.setIpAddress(ip);

        if (match.valid()) {
            punch.setStatus(PunchStatus.VALID);
            return attendancePunchRepository.save(punch);
        }

        punch.setStatus(PunchStatus.REJECTED);
        attendancePunchRepository.save(punch);
        throw new IllegalStateException("You are not within approved location radius.");
    }

    public List<AttendancePunch> byUser(Long userId) {
        return attendancePunchRepository.findByUserIdOrderByServerTimestampDesc(userId);
    }
}
