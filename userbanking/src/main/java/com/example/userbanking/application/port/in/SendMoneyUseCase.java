package com.example.userbanking.application.port.in;

import java.math.BigDecimal;
import java.util.UUID;
import com.example.userbanking.domain.Transfer;

public interface SendMoneyUseCase {
    Transfer sendMoney(UUID fromAccountId, UUID toAccountId, BigDecimal amount0);
}
