package com.example.userbanking.application.service;

import com.example.userbanking.application.port.in.AuthUseCase;
import com.example.userbanking.application.port.out.UserRepositoryPort;
import java.util.UUID;
import com.example.userbanking.domain.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthUseCaseImpl implements AuthUseCase{
    private final UserRepositoryPort userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthUseCaseImpl(UserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String login(String username, String password) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        return "jwt-token.placeholder-for-" + username;
    }

    @Override
    public void register(String username, String password, String email) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("User already exists");
        }
        String hashedPassword = passwordEncoder.encode(password);
        User newUser = new User(UUID.randomUUID(), username, hashedPassword, email);
        userRepository.save(newUser);
    }

    @Override
    public void logout(String token) {
        System.out.println("Token invalidated: " + token);
    }
}
