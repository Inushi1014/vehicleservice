package com.example.vehicleservice.controller;

import com.example.vehicleservice.model.vehicle;
import com.example.vehicleservice.service.vehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class vehicleController {

    @Autowired
    private vehicleService vehicleService;

    // --- 1️⃣ Retrieve all vehicles by service year ---
    @GetMapping("/year/{year}")
    public List<vehicle> getVehiclesByServiceYear(@PathVariable int year) {
        return vehicleService.getVehiclesByServiceYear(year);
    }

    // --- 2️⃣ Retrieve only vehicle type by service ID ---
    @GetMapping("/type/{serviceId}")
    public ResponseEntity<String> getVehicleTypeByServiceId(@PathVariable Long serviceId) {
        String type = vehicleService.getVehicleTypeByServiceId(serviceId);
        if (type == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(type);
    }

    // --- 3️⃣ Delete all vehicle records for a given year ---
    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteVehiclesByServiceYear(@PathVariable int year) {
        vehicleService.deleteVehiclesByServiceYear(year);
        return ResponseEntity.ok("Deleted all records for service year: " + year);
    }

    // --- Optional: Add new vehicle ---
    @PostMapping
    public vehicle addVehicle(@RequestBody vehicle vehicle) {
        return vehicleService.saveVehicle(vehicle);
    }
}
