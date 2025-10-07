package com.alquiautos.alquiautos.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CAR")
public class Car extends Vehicle {
    public Car() {}
    public Car(String plate, String brand, Category category, double baseRatePerDay) {
        super(plate, brand, category, baseRatePerDay);
    }
}
