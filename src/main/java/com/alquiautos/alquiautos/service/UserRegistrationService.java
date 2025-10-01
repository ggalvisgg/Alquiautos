package com.alquiautos.alquiautos.service;

import com.alquiautos.alquiautos.model.User;
import com.alquiautos.alquiautos.repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class UserRegistrationService {
    private final UserRepository userRepo;

    public UserRegistrationService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User register(String email, String password, String fullName) {
        if (userRepo.findByEmail(email) != null) {
            throw new IllegalArgumentException("Email already registered");
        }
        String id = UUID.randomUUID().toString();
        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        User u = new User(id, email, hash, fullName);
        userRepo.save(u);
        return u;
    }
    
}
