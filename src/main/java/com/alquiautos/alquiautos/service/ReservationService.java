package com.alquiautos.alquiautos.service;

import com.alquiautos.alquiautos.model.Category;
import com.alquiautos.alquiautos.model.Reservation;
import com.alquiautos.alquiautos.model.Vehicle;
import com.alquiautos.alquiautos.repository.ReservationRepository;
import com.alquiautos.alquiautos.repository.VehicleRepository;

import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepo;
    private final VehicleRepository vehicleRepo;
    private final PriceService priceService;

    public ReservationService(ReservationRepository reservationRepo, VehicleRepository vehicleRepo, PriceService priceService) {
        this.reservationRepo = reservationRepo;
        this.vehicleRepo = vehicleRepo;
        this.priceService = priceService;
    }

    public Reservation createReservation(String userId, String plate, LocalDate start, LocalDate end) {
        Vehicle v = vehicleRepo.findByPlate(plate);
        if (v == null) throw new IllegalArgumentException("Vehicle not found");
        if (!v.isAvailable()) throw new IllegalStateException("Vehicle not available");

        // Check overlapping reservations
        List<Reservation> overlaps = reservationRepo.findByVehicleAndPeriod(plate, start, end);
        if (!overlaps.isEmpty()) throw new IllegalStateException("Vehicle already reserved in that period");

        // calculate price
        int days = (int) ChronoUnit.DAYS.between(start, end) + 1;
        double total = priceService.calculate(v.getCategory(), v.getBaseRatePerDay(), days);

        // create reservation
        Reservation r = new Reservation(UUID.randomUUID().toString(), userId, plate, start, end, total);
        reservationRepo.save(r);

        // mark vehicle as unavailable (business decision: block until return)
        v.setAvailable(false);
        vehicleRepo.save(v);

        return r;
    }
}
