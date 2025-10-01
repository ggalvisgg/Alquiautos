package com.alquiautos.alquiautos.service;

import com.alquiautos.alquiautos.model.Category;
import com.alquiautos.alquiautos.strategy.EconomyTariff;
import com.alquiautos.alquiautos.strategy.PremiumTariff;
import com.alquiautos.alquiautos.strategy.TariffStrategy;

import org.springframework.stereotype.Service;

@Service
public class PriceService {
    public double calculate(Category category, double baseRate, int days) {
        TariffStrategy strat;
        switch(category) {
            case ECONOMY: strat = new EconomyTariff(); break;
            case PREMIUM: strat = new PremiumTariff(); break;
            default: strat = new EconomyTariff(); break;
        }
        return strat.calculate(baseRate, days);
    }
}
