package com.example.userbanking.application.port.out;

import java.util.Optional;
import java.util.UUID;
import com.example.userbanking.domain.Account;

public interface AccountRepositoryPort {
    Optional<Account> findById(UUID id);
    void save(Account account);
    Optional<Account> findByUserId(String userId);
}
