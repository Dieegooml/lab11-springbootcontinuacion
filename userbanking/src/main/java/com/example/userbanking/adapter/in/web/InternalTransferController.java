package com.example.userbanking.adapter.in.web;

import org.springframework.web.bind.annotation.*;
import com.example.userbanking.application.port.in.SendMoneyUseCase;
import com.example.userbanking.domain.Transfer;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/internal/transfers")
public class InternalTransferController {
    private final SendMoneyUseCase sendMoneyUseCase;

    public InternalTransferController(SendMoneyUseCase sendMoneyUseCase) {
        this.sendMoneyUseCase = sendMoneyUseCase;
    }

    @PostMapping
    public Transfer transfers(@RequestBody TransferRequest request, @RequestHeader("Authorization") String token) {
        return sendMoneyUseCase.sendMoney(
                request.getFromAccountId(),
                request.getToAccountId(),
                request.getAmount()
        );
    }

    // ---------- CLASE TRANSFER REQUEST CON GETTERS Y SETTERS ----------
    public static class TransferRequest {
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
