package com.alquiautos.alquiautos.strategy;

public class EconomyTariff implements TariffStrategy {
    @Override
    public double calculate(double baseRatePerDay, int days) {
        return baseRatePerDay * days;
    }
}
