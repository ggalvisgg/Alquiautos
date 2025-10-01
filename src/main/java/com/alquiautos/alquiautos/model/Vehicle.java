package com.alquiautos.alquiautos.model;

public class Vehicle {
    private String plate;
    private String brand;
    private Category category;
    private boolean available;
    private double baseRatePerDay;

    public Vehicle(String plate, String brand, Category category, double baseRatePerDay) {
        this.plate = plate;
        this.brand = brand;
        this.category = category;
        this.available = true;
        this.baseRatePerDay = baseRatePerDay;
    }

    // getters and setters
    public String getPlate() {
        return plate;
    }
    public void setPlate(String plate) {
        this.plate = plate;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public Category getCategory() {
        return category;
    }
    public void setCategory(Category category) {
        this.category = category;
    }
    public double getBaseRatePerDay() {
        return baseRatePerDay;
    }
    public void setBaseRatePerDay(double baseRatePerDay) {
        this.baseRatePerDay = baseRatePerDay;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    // equals/hashCode based on plate
    // isAvailable(), setAvailable(...)
}
