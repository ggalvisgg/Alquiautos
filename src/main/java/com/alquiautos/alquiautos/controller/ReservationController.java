package com.alquiautos.alquiautos.controller;

import com.alquiautos.alquiautos.model.Reservation;
import com.alquiautos.alquiautos.service.ReservationService;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Reservation create(@RequestParam String userId,
                              @RequestParam String plate,
                              @RequestParam String start, // yyyy-MM-dd
                              @RequestParam String end) {
        LocalDate s = LocalDate.parse(start);
        LocalDate e = LocalDate.parse(end);
        return service.createReservation(userId, plate, s, e);
    }
}
