package com.example.vehiclemanagement.service;

import com.example.vehiclemanagement.model.Vehicle;
import com.example.vehiclemanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    // ADD VEHICLE
    public Vehicle addVehicle(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    // GET ALL VEHICLES
    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }

    // UPDATE VEHICLE
    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        Vehicle existing = repository.findById(id).orElseThrow();
        existing.setVehicleNumber(vehicle.getVehicleNumber());
        existing.setOwnerName(vehicle.getOwnerName());
        return repository.save(existing);
    }

    // DELETE VEHICLE
    public void deleteVehicle(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }
}
