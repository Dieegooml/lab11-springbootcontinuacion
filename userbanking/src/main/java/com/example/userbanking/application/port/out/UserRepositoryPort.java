package com.example.userbanking.application.port.out;

import java.util.Optional;

import com.example.userbanking.domain.User;

public interface UserRepositoryPort {
    Optional<User> findByUsername(String username);
    void save(User user);
}
