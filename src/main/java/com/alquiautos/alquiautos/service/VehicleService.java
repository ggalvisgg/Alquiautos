package com.alquiautos.alquiautos.service;

import com.alquiautos.alquiautos.model.Category;
import com.alquiautos.alquiautos.model.Vehicle;
import com.alquiautos.alquiautos.repository.VehicleRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository repo;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
    }

    public void registerVehicle(Vehicle v) {
        if (repo.findByPlate(v.getPlate()) != null) {
            throw new IllegalArgumentException("Plate already exists");
        }
        repo.save(v);
    }

    public List<Vehicle> listAvailable() {
        return repo.findByAvailableTrue();
    }

    public List<Vehicle> listByCategory(Category c) {
        return repo.findByCategory(c);
    }

    public void setAvailability(String plate, boolean available) {
        Vehicle v = repo.findByPlate(plate);
        if (v == null) throw new IllegalArgumentException("No vehicle");
        v.setAvailable(available);
        repo.save(v);
    }
}
