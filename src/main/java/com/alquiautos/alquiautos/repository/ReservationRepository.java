package com.alquiautos.alquiautos.repository;

import java.time.LocalDate;
import java.util.List;

import com.alquiautos.alquiautos.model.Reservation;

public interface ReservationRepository {
    void save(Reservation r);
    List<Reservation> findByVehicleAndPeriod(String plate, LocalDate start, LocalDate end);
    List<Reservation> findByUser(String userId);
}
