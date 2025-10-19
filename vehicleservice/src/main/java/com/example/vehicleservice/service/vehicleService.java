package com.example.vehicleservice.service;

import com.example.vehicleservice.model.vehicle;
import com.example.vehicleservice.repository.vehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class vehicleService {

    @Autowired
    private vehicleRepository vehicleRepository;

    // 1️⃣ Get vehicles by service year
    public List<vehicle> getVehiclesByServiceYear(int year) {
        return vehicleRepository.findByServiceYear(year);
    }

    // 2️⃣ Get vehicle type by service ID
    public String getVehicleTypeByServiceId(Long serviceId) {
        return vehicleRepository.findVehicleTypeByServiceId(serviceId);
    }

    // 3️⃣ Delete all vehicles by service year
    public void deleteVehiclesByServiceYear(int year) {
        vehicleRepository.deleteByServiceYear(year);
    }

    // Optional: Save new vehicle
    public vehicle saveVehicle(vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
}

