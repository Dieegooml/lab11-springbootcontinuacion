package com.example.userbanking.application.port.in;

public interface AuthUseCase {
    String login(String username, String password);
    void register(String username, String password, String email);
    void logout(String token);
}
