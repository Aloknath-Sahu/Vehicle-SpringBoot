package com.example.Vehicle.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Vehicle.entity.Vehicle;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    boolean existsByRegistrationNumber(String registrationNumber);

    boolean existsByRegistrationNumberAndVehicleIdNot(
            String registrationNumber, Integer vehicleId);

    List<Vehicle> findByBrandContainingIgnoreCaseOrModelContainingIgnoreCase(
            String brand, String model);
}
