package com.alquiautos.alquiautos.repository.impl;

import com.alquiautos.alquiautos.model.User;
import com.alquiautos.alquiautos.repository.UserRepository;

import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final ConcurrentHashMap<String, User> byId = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, User> byEmail = new ConcurrentHashMap<>();

    @Override
    public void save(User user) {
        byId.put(user.getId(), user);
        byEmail.put(user.getEmail(), user);
    }

    @Override
    public User findByEmail(String email) {
        return byEmail.get(email);
    }

    @Override
    public User findById(String id) {
        return byId.get(id);
    }
}
