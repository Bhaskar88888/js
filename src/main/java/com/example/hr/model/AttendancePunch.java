package com.example.hr.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "attendance_punches")
public class AttendancePunch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private PunchType punchType;

    @Enumerated(EnumType.STRING)
    private PunchStatus status;

    private Instant serverTimestamp;
    private double latitude;
    private double longitude;
    private Double accuracyMeters;
    private double distanceMeters;
    private String matchedLocation;
    private String selfieUrl;
    private String deviceDetails;
    private String ipAddress;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public PunchType getPunchType() { return punchType; }
    public void setPunchType(PunchType punchType) { this.punchType = punchType; }
    public PunchStatus getStatus() { return status; }
    public void setStatus(PunchStatus status) { this.status = status; }
    public Instant getServerTimestamp() { return serverTimestamp; }
    public void setServerTimestamp(Instant serverTimestamp) { this.serverTimestamp = serverTimestamp; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public Double getAccuracyMeters() { return accuracyMeters; }
    public void setAccuracyMeters(Double accuracyMeters) { this.accuracyMeters = accuracyMeters; }
    public double getDistanceMeters() { return distanceMeters; }
    public void setDistanceMeters(double distanceMeters) { this.distanceMeters = distanceMeters; }
    public String getMatchedLocation() { return matchedLocation; }
    public void setMatchedLocation(String matchedLocation) { this.matchedLocation = matchedLocation; }
    public String getSelfieUrl() { return selfieUrl; }
    public void setSelfieUrl(String selfieUrl) { this.selfieUrl = selfieUrl; }
    public String getDeviceDetails() { return deviceDetails; }
    public void setDeviceDetails(String deviceDetails) { this.deviceDetails = deviceDetails; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}
