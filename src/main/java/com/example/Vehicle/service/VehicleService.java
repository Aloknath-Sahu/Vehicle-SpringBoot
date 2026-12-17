package com.example.Vehicle.service;

import com.example.Vehicle.entity.Vehicle;
import com.example.Vehicle.repository.VehicleRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public List<Vehicle> getAll(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }

        return repository
                .findByBrandContainingIgnoreCaseOrModelContainingIgnoreCase(
                        keyword.trim(), keyword.trim());
    }

    public Vehicle getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vehicle not found with id: " + id));
    }

    public Vehicle create(Vehicle vehicle) {

        if (repository.existsByRegistrationNumber(
                vehicle.getRegistrationNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A vehicle with this registration number already exists");
        }

        vehicle.setVehicleId(null);

        return repository.save(vehicle);
    }

    public Vehicle update(Integer id, Vehicle request) {

        Vehicle vehicle = getById(id);

        if (repository.existsByRegistrationNumberAndVehicleIdNot(
                request.getRegistrationNumber(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another vehicle already uses this registration number");
        }

        vehicle.setBrand(request.getBrand().trim());
        vehicle.setModel(request.getModel().trim());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setFuelType(request.getFuelType());
        vehicle.setManufacturingYear(request.getManufacturingYear());
        vehicle.setPrice(request.getPrice());
        vehicle.setRegistrationNumber(
                request.getRegistrationNumber().trim().toUpperCase());

        return repository.save(vehicle);
    }

    public void delete(Integer id) {
        Vehicle vehicle = getById(id);
        repository.delete(vehicle);
    }
}