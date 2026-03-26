package com.company.wallet_service.infrastructure.wallet;

import com.company.wallet_service.domain.wallet.Wallet;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WalletEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Column(name = "dat_created", nullable = false, updatable = false)
    private LocalDateTime datCreated;

    @Column(name = "dat_updated", nullable = false)
    private LocalDateTime datUpdated;

    public static WalletEntity fromDomain(Wallet domain) {
        if (domain == null) {
            throw new IllegalArgumentException("Wallet cannot be null");
        }

        WalletEntity entity = new WalletEntity();
        entity.setId(domain.getId());
        entity.setBalance(domain.getBalance());
        entity.setDatCreated(domain.getDatCreated());
        entity.setDatUpdated(domain.getDatUpdated());
        return entity;
    }

    public Wallet toDomain() {
        return new Wallet(
                this.id,
                this.balance,
                this.datCreated,
                this.datUpdated
        );
    }

    @PrePersist
    protected void onCreate() {
        if (datCreated == null) {
            datCreated = LocalDateTime.now();
        }
        if (datUpdated == null) {
            datUpdated = LocalDateTime.now();
        }
        if (balance != null) {
            balance = balance.setScale(2, RoundingMode.HALF_EVEN);
        }
    }

    @PreUpdate
    protected void onUpdate() {
        datUpdated = LocalDateTime.now();
        if (balance != null) {
            balance = balance.setScale(2, RoundingMode.HALF_EVEN);
        }
    }
}

