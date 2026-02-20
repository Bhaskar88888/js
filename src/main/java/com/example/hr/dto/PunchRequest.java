package com.example.hr.dto;

import com.example.hr.model.PunchType;
import jakarta.validation.constraints.NotNull;

public class PunchRequest {
    @NotNull
    private Long userId;
    @NotNull
    private PunchType punchType;
    private double latitude;
    private double longitude;
    private Double accuracyMeters;
    private String selfieUrl;
    private String deviceDetails;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public PunchType getPunchType() { return punchType; }
    public void setPunchType(PunchType punchType) { this.punchType = punchType; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public Double getAccuracyMeters() { return accuracyMeters; }
    public void setAccuracyMeters(Double accuracyMeters) { this.accuracyMeters = accuracyMeters; }
    public String getSelfieUrl() { return selfieUrl; }
    public void setSelfieUrl(String selfieUrl) { this.selfieUrl = selfieUrl; }
    public String getDeviceDetails() { return deviceDetails; }
    public void setDeviceDetails(String deviceDetails) { this.deviceDetails = deviceDetails; }
}
