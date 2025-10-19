package com.example.vehicleservice.repository;

import com.example.vehicleservice.model.vehicle;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
public interface vehicleRepository extends JpaRepository<vehicle, Long> {

    // 1️⃣ Retrieve vehicles by service year
    List<vehicle> findByServiceYear(int serviceYear);

    // 2️⃣ Retrieve only vehicle type by service ID
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // 3️⃣ Delete all vehicles by service year
    @Transactional
    @Modifying
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :year")
    void deleteByServiceYear(@Param("year") int year);
}
