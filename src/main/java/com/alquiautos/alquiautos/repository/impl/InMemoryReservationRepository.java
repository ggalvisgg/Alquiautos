package com.alquiautos.alquiautos.repository.impl;

import com.alquiautos.alquiautos.model.Reservation;
import com.alquiautos.alquiautos.repository.ReservationRepository;

import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Repository
public class InMemoryReservationRepository implements ReservationRepository {
    private final List<Reservation> list = new CopyOnWriteArrayList<>();

    @Override
    public void save(Reservation r) {
        list.add(r);
    }

    @Override
    public List<Reservation> findByVehicleAndPeriod(String plate, LocalDate start, LocalDate end) {
        return list.stream()
                .filter(r -> r.getVehiclePlate().equals(plate) &&
                        !(r.getEndDate().isBefore(start) || r.getStartDate().isAfter(end)))
                .collect(Collectors.toList());
    }

    @Override
    public List<Reservation> findByUser(String userId) {
        return list.stream().filter(r -> r.getUserId().equals(userId)).collect(Collectors.toList());
    }
}