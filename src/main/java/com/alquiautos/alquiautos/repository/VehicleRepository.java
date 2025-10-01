package com.alquiautos.alquiautos.repository;

import java.util.List;

import com.alquiautos.alquiautos.model.Vehicle;

public interface VehicleRepository {
    void save(Vehicle v);
    Vehicle findByPlate(String plate);
    List<Vehicle> findAvailable();
    List<Vehicle> findByCategory(com.alquiautos.alquiautos.model.Category category);
}