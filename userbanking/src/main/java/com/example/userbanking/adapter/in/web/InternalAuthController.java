package com.example.userbanking.adapter.in.web;

import org.springframework.web.bind.annotation.*;
import com.example.userbanking.application.port.in.AuthUseCase;
import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/internal/auth")
public class InternalAuthController {
    private final AuthUseCase authUseCase;

    public InternalAuthController(AuthUseCase authUseCase) {
        this.authUseCase = authUseCase;
    }

    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest request) {
        authUseCase.register(request.getUsername(), request.getPassword(), request.getEmail());
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authUseCase.login(request.getUsername(), request.getPassword());
    }

    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String token) {
        authUseCase.logout(token.replace("Bearer ", ""));
    }

    @GetMapping("/transfer-form")
    public String transferForm(@RequestHeader("Authorization") String token) {
        return "<html><body><h2>Transfer Form</h2>"
                + "<form action='/api/transfers' method='post'>"
                + "From Account ID: <input type='text' name='fromAccountId'><br>"
                + "To Account ID: <input type='text' name='toAccountId'><br>"
                + "Amount: <input type='number' step='0.01' name='amount'><br>"
                + "<button type='submit'>Transfer</button></form></body></html>";
    }

    // ---------- CLASES DE REQUEST CON GETTERS Y SETTERS ----------
    static class RegisterRequest {
        private String username;
        private String password;
        private String email;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    static class TransferRequest {
        private UUID fromAccountId;
        private UUID toAccountId;
        private BigDecimal amount;

        public UUID getFromAccountId() { return fromAccountId; }
        public void setFromAccountId(UUID fromAccountId) { this.fromAccountId = fromAccountId; }
        public UUID getToAccountId() { return toAccountId; }
        public void setToAccountId(UUID toAccountId) { this.toAccountId = toAccountId; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
    }
}
