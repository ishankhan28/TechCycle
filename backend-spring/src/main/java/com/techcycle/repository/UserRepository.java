package com.techcycle.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techcycle.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // used by login (CustomUserDetailsService)
    Optional<User> findByEmail(String email);

    // used by register, to stop duplicate emails
    boolean existsByEmail(String email);
}
