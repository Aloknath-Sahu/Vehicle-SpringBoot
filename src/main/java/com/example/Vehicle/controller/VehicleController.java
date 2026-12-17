package com.example.Vehicle.controller;

import com.example.Vehicle.entity.Vehicle;
import com.example.Vehicle.service.VehicleService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")

public class VehicleController {
    private final VehicleService VehicleService;

    public VehicleController(VehicleService VehicleService) {
        this.VehicleService = VehicleService;
    }

    @GetMapping
    public List<Vehicle> getAllVehicles(@RequestParam(required = false) String keyword){
        return VehicleService.getAll(keyword);
    }

    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Integer id){
        return VehicleService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle createVehicle(@Valid @RequestBody Vehicle vehicle){
        return VehicleService.create(vehicle);
    }

    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable Integer id, @Valid @RequestBody Vehicle vehicle){
        return VehicleService.update(id, vehicle);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicle(@PathVariable Integer id){
        VehicleService.delete(id);
    } 
}
