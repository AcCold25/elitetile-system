package com.example.demo.model;

public class ProjectRequest {
    // These names must match the keys in your JavaScript 'formData' object exactly
    private String fullName;
    private String email;
    private String serviceType;
    private String sqft;
    private String vision;

    // Getters and Setters (Required for Spring to map the JSON)
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getSqft() { return sqft; }
    public void setSqft(String sqft) { this.sqft = sqft; }

    public String getVision() { return vision; }
    public void setVision(String vision) { this.vision = vision; }
}
