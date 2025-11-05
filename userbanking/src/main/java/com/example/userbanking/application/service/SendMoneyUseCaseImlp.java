package com.example.userbanking.application.service;

import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.stereotype.Service;
import com.example.userbanking.application.port.in.SendMoneyUseCase;
import com.example.userbanking.application.port.out.AccountRepositoryPort;
import com.example.userbanking.application.port.out.NotificationPort;
import com.example.userbanking.domain.*;

@Service
public class SendMoneyUseCaseImlp implements SendMoneyUseCase{
    private final AccountRepositoryPort accountRepository;
    private final NotificationPort notificationPort;

    public SendMoneyUseCaseImlp(AccountRepositoryPort accountRepository, NotificationPort notificationPort) {
        this.accountRepository = accountRepository;
        this.notificationPort = notificationPort;
    }

    @Override
    public Transfer sendMoney(UUID fromAccountId, UUID toAccountId, BigDecimal amount) {
        Account from = accountRepository.findById(fromAccountId).orElseThrow(() -> new IllegalArgumentException("From account not found"));
        Account to = accountRepository.findById(toAccountId).orElseThrow(() -> new IllegalArgumentException("To account not found"));

        from.debit(amount);
        to.credit(amount);

        accountRepository.save(from);
        accountRepository.save(to);

        Transfer transfer = new Transfer(UUID.randomUUID(), fromAccountId, toAccountId, amount); 
        notificationPort.sendNotification("Transfer completed: " + amount);
        return transfer;
    }
}
