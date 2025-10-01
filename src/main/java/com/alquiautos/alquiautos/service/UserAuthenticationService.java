package com.alquiautos.alquiautos.service;

import com.alquiautos.alquiautos.model.User;
import com.alquiautos.alquiautos.repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class UserAuthenticationService {
    private final UserRepository userRepo;

    public UserAuthenticationService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public boolean authenticate(String email, String password) {
        User u = userRepo.findByEmail(email);
        if (u == null) return false;
        return BCrypt.checkpw(password, u.getPasswordHash());
    }
}
