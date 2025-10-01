package com.alquiautos.alquiautos.strategy;

public class PremiumTariff implements TariffStrategy {
    @Override
    public double calculate(double baseRatePerDay, int days) {
        return baseRatePerDay * 1.5 * days;
    }
}
