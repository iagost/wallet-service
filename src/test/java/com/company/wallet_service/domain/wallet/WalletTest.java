package com.company.wallet_service.domain.wallet;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {

    @Test
    void shouldCreateWalletWithInitialBalance() {
        BigDecimal initialBalance = new BigDecimal("100.00");
        Wallet wallet = new Wallet(initialBalance);

        assertNotNull(wallet);
        assertEquals(initialBalance.setScale(2, RoundingMode.HALF_EVEN), wallet.getBalance());
        assertNotNull(wallet.getDatCreated());
        assertNotNull(wallet.getDatUpdated());
    }

    @Test
    void shouldCreateWalletWithZeroBalance() {
        Wallet wallet = new Wallet(BigDecimal.ZERO);

        assertNotNull(wallet);
        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN), wallet.getBalance());
    }

    @Test
    void shouldThrowExceptionWhenCreatingWalletWithNullBalance() {
        assertThrows(IllegalArgumentException.class, () -> new Wallet(null));
    }

    @Test
    void shouldThrowExceptionWhenCreatingWalletWithNegativeBalance() {
        BigDecimal negativeBalance = new BigDecimal("-10.00");
        assertThrows(IllegalArgumentException.class, () -> new Wallet(negativeBalance));
    }

    @Test
    void shouldCreateWalletWithAllAttributes() {
        BigDecimal balance = new BigDecimal("100.00");
        LocalDateTime now = LocalDateTime.now();
        
        Wallet wallet = new Wallet(1L, balance, now, now);

        assertEquals(1L, wallet.getId());
        assertEquals(balance.setScale(2, RoundingMode.HALF_EVEN), wallet.getBalance());
        assertEquals(now, wallet.getDatCreated());
        assertEquals(now, wallet.getDatUpdated());
    }

    @Test
    void shouldRoundBalanceToTwoDecimalPlaces() {
        BigDecimal balance = new BigDecimal("100.555");
        Wallet wallet = new Wallet(balance);

        assertEquals(new BigDecimal("100.56").setScale(2, RoundingMode.HALF_EVEN), wallet.getBalance());
    }

    @Test
    void shouldUpdateBalanceCorrectly() {
        Wallet wallet = new Wallet(new BigDecimal("100.00"));
        LocalDateTime oldUpdatedDate = wallet.getDatUpdated();
        
        wallet.updateBalance(new BigDecimal("200.00"));

        assertEquals(new BigDecimal("200.00").setScale(2, RoundingMode.HALF_EVEN), wallet.getBalance());
        assertTrue(wallet.getDatUpdated().isAfter(oldUpdatedDate) || wallet.getDatUpdated().isEqual(oldUpdatedDate));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingWithNullBalance() {
        Wallet wallet = new Wallet(new BigDecimal("100.00"));
        
        assertThrows(IllegalArgumentException.class, () -> wallet.updateBalance(null));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingWithNegativeBalance() {
        Wallet wallet = new Wallet(new BigDecimal("100.00"));
        
        assertThrows(IllegalArgumentException.class, () -> wallet.updateBalance(new BigDecimal("-10.00")));
    }
}

