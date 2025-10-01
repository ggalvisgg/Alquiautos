package com.alquiautos.alquiautos.controller;

import com.alquiautos.alquiautos.model.Vehicle;
import com.alquiautos.alquiautos.service.VehicleService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public void register(@RequestBody Vehicle v) {
        service.registerVehicle(v);
    }

    @GetMapping("/available")
    public List<Vehicle> available() {
        return service.listAvailable();
    }

    @PostMapping("/{plate}/availability")
    public void setAvailability(@PathVariable String plate, @RequestParam boolean available) {
        service.setAvailability(plate, available);
    }
}
