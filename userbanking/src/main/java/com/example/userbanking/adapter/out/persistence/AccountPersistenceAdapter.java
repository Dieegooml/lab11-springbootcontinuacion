package com.example.userbanking.adapter.out.persistence;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Component;
import com.example.userbanking.application.port.out.AccountRepositoryPort;
import com.example.userbanking.domain.Account;

@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final AccountRepository accountRepository;

    public AccountPersistenceAdapter(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return accountRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Account> findByUserId(String userId) {
        return accountRepository.findByUserId(userId).map(this::toDomain);
    }

    @Override
    public void save(Account account) {
        AccountEntity entity = toEntity(account);
        accountRepository.save(entity);
    }

    private Account toDomain(AccountEntity entity) {
        return new Account(entity.getId(),entity.getUserId(),entity.getBalance(),entity.getCurrency()
        );
    }

    private AccountEntity toEntity(Account domain) {
        AccountEntity entity = new AccountEntity();
        entity.setId(domain.getId());
        entity.setUserId(domain.getUserId());
        entity.setBalance(domain.getBalance());
        entity.setCurrency(domain.getCurrency());
        return entity;
    }
}
