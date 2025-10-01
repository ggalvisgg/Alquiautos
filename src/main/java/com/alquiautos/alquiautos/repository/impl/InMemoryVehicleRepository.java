package com.alquiautos.alquiautos.repository.impl;

import com.alquiautos.alquiautos.model.Category;
import com.alquiautos.alquiautos.model.Vehicle;
import com.alquiautos.alquiautos.repository.VehicleRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryVehicleRepository implements VehicleRepository {
    private final ConcurrentHashMap<String, Vehicle> store = new ConcurrentHashMap<>();

    @Override
    public void save(Vehicle v) {
        store.put(v.getPlate(), v);
    }

    @Override
    public Vehicle findByPlate(String plate) {
        return store.get(plate);
    }

    @Override
    public List<Vehicle> findAvailable() {
        return store.values().stream().filter(Vehicle::isAvailable).collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> findByCategory(Category category) {
        return store.values().stream()
                .filter(v -> v.getCategory() == category)
                .collect(Collectors.toList());
    }
}
