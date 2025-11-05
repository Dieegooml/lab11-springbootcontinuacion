package com.example.apirest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.apirest.dto.*;
import com.example.apirest.client.BankingClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PublicApiController {
    @Autowired
    private BankingClient bankingClient;

    @PostMapping("/auth/register")
    public void register(@RequestBody RegisterRequest request) {
        bankingClient.register(request);
    }
    
    @PostMapping("/auth/login")
    public String login(@RequestBody LoginRequest request) {
        return bankingClient.login(request);
    }
    
    @PostMapping("/auth/logout")
    public void logout(@RequestHeader("Authorization") String token) {
        bankingClient.logout("Bearer " + token.replace("Bearer", ""));
    }
    
    @PostMapping("/transfers")
    public Object transfer(@RequestBody TransferRequest request, @RequestHeader(value = "Authorization", required = false) String token) {
        return bankingClient.transfers(request, "Bearer " + token.replace("Bearer", ""));
    }

    @GetMapping("/auth/transfer-form")
    public String transferForm(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null) token = "";
        return bankingClient.transferForm("Bearer " + token.replace("Bearer", ""));
    }
}
