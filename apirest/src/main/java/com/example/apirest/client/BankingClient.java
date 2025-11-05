package com.example.apirest.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import com.example.apirest.dto.TransferRequest;
import com.example.apirest.dto.RegisterRequest;
import com.example.apirest.dto.LoginRequest;

@FeignClient(name = "user-banking-service", url = "${user-banking.url:http://user-banking-service:8081}")
public interface BankingClient {
    @PostMapping("/internal/auth/register")
    void register(@RequestBody RegisterRequest request);

    @PostMapping("/internal/auth/login")
    String login(@RequestBody LoginRequest request);

    @PostMapping("/internal/auth/logout")
    void logout(@RequestHeader("Authorization") String token);

    @PostMapping("/internal/transfers")
    Object transfers(@RequestBody TransferRequest request, @RequestHeader("Authorization") String token);

    @GetMapping("/internal/auth/transfer-form")
    String transferForm(@RequestHeader("Authorization") String token);
}
