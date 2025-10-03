package com.alquiautos.alquiautos.repository;

import java.util.List;

import com.alquiautos.alquiautos.model.Category;
import com.alquiautos.alquiautos.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {
    Vehicle findByPlate(String plate);
    List<Vehicle> findByAvailableTrue();
    List<Vehicle> findByCategory(Category category);
}