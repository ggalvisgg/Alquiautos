package com.alquiautos.alquiautos.repository;

import com.alquiautos.alquiautos.model.User;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
    User findById(String id);
}
