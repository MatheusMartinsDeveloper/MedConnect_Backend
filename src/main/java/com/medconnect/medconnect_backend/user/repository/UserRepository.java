package com.medconnect.medconnect_backend.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medconnect.medconnect_backend.user.entity.User;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository
        extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
}