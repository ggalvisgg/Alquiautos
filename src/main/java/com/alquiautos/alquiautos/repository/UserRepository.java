package com.alquiautos.alquiautos.repository;

import com.alquiautos.alquiautos.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByEmail(String email);
}
