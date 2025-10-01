package com.alquiautos.alquiautos.controller;

import com.alquiautos.alquiautos.dto.RegisterRequest;
import com.alquiautos.alquiautos.model.User;
import com.alquiautos.alquiautos.service.UserAuthenticationService;
import com.alquiautos.alquiautos.service.UserRegistrationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRegistrationService registrationService;
    private final UserAuthenticationService authService;

    public UserController(UserRegistrationService registrationService, UserAuthenticationService authService) {
        this.registrationService = registrationService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        return registrationService.register(req.getEmail(), req.getPassword(), req.getFullName());
    }

    @PostMapping("/login")
    public boolean login(@RequestBody RegisterRequest req) {
        return authService.authenticate(req.getEmail(), req.getPassword());
    }
}
