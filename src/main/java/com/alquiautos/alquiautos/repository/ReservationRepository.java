package com.alquiautos.alquiautos.repository;

import java.time.LocalDate;
import java.util.List;

import com.alquiautos.alquiautos.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservationRepository extends JpaRepository<Reservation, String> {
    @Query("SELECT r FROM Reservation r WHERE r.vehiclePlate = :plate AND NOT (r.endDate < :start OR r.startDate > :end)")
    List<Reservation> findByVehicleAndPeriod(@Param("plate") String plate, @Param("start") LocalDate start, @Param("end") LocalDate end);

    List<Reservation> findByUserId(String userId);
}
