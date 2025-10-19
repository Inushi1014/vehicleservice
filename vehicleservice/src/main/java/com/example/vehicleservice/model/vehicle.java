package com.example.vehicleservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String vehicleType;
    private int serviceYear;
    private String ownerName;
    private String description;

    // --- Constructors ---
    public vehicle() {}

    public vehicle(String vehicleType, int serviceYear, String ownerName, String description) {
        this.vehicleType = vehicleType;
        this.serviceYear = serviceYear;
        this.ownerName = ownerName;
        this.description = description;
    }

    // --- Getters and Setters ---
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getServiceYear() {
        return serviceYear;
    }

    public void setServiceYear(int serviceYear) {
        this.serviceYear = serviceYear;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

