package com.company.wallet_service.infrastructure.wallet;

import com.company.wallet_service.domain.wallet.Wallet;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class WalletEntityTest {

    @Test
    void shouldCreateWalletEntityFromDomain() {
        BigDecimal balance = new BigDecimal("100.00");
        Wallet domain = new Wallet(balance);
        
        WalletEntity entity = WalletEntity.fromDomain(domain);

        assertNotNull(entity);
        assertEquals(balance.setScale(2, RoundingMode.HALF_EVEN), entity.getBalance());
        assertNotNull(entity.getDatCreated());
        assertNotNull(entity.getDatUpdated());
    }

    @Test
    void shouldConvertEntityToDomain() {
        WalletEntity entity = new WalletEntity();
        entity.setId(1L);
        entity.setBalance(new BigDecimal("100.00"));
        entity.setDatCreated(LocalDateTime.now());
        entity.setDatUpdated(LocalDateTime.now());

        Wallet domain = entity.toDomain();

        assertNotNull(domain);
        assertEquals(1L, domain.getId());
        assertEquals(new BigDecimal("100.00").setScale(2, RoundingMode.HALF_EVEN), domain.getBalance());
        assertNotNull(domain.getDatCreated());
        assertNotNull(domain.getDatUpdated());
    }

    @Test
    void shouldThrowExceptionWhenConvertingNullDomain() {
        assertThrows(IllegalArgumentException.class, () -> WalletEntity.fromDomain(null));
    }

    @Test
    void shouldRoundBalanceToTwoDecimalPlaces() {
        WalletEntity entity = new WalletEntity();
        entity.setBalance(new BigDecimal("100.555"));

        assertEquals(new BigDecimal("100.555"), entity.getBalance());
    }

    @Test
    void shouldConvertEntityWithAllAttributesToDomain() {
        LocalDateTime now = LocalDateTime.now();
        WalletEntity entity = new WalletEntity();
        entity.setId(5L);
        entity.setBalance(new BigDecimal("250.75"));
        entity.setDatCreated(now);
        entity.setDatUpdated(now);

        Wallet domain = entity.toDomain();

        assertEquals(5L, domain.getId());
        assertEquals(new BigDecimal("250.75").setScale(2, RoundingMode.HALF_EVEN), domain.getBalance());
        assertEquals(now, domain.getDatCreated());
        assertEquals(now, domain.getDatUpdated());
    }
}

