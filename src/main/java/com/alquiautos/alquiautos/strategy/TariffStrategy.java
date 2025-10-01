package com.alquiautos.alquiautos.strategy;

public interface TariffStrategy {
    double calculate(double baseRatePerDay, int days);
}
