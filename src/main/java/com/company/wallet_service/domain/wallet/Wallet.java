package com.company.wallet_service.domain.wallet;

import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Getter
public class Wallet {

    private Long id;
    private BigDecimal balance;
    private LocalDateTime datCreated;
    private LocalDateTime datUpdated;

    public Wallet(BigDecimal balance) {
        validateBalance(balance);
        this.balance = balance.setScale(2, RoundingMode.HALF_EVEN);
        this.datCreated = LocalDateTime.now();
        this.datUpdated = LocalDateTime.now();
    }

    public Wallet(Long id, BigDecimal balance, LocalDateTime datCreated, LocalDateTime datUpdated) {
        validateBalance(balance);
        this.id = id;
        this.balance = balance.setScale(2, RoundingMode.HALF_EVEN);
        this.datCreated = datCreated;
        this.datUpdated = datUpdated;
    }

    public void updateBalance(BigDecimal newBalance) {
        validateBalance(newBalance);
        this.balance = newBalance.setScale(2, RoundingMode.HALF_EVEN);
        this.datUpdated = LocalDateTime.now();
    }

    private void validateBalance(BigDecimal balance) {
        if (balance == null) {
            throw new IllegalArgumentException("Balance cannot be null");
        }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
    }
}

