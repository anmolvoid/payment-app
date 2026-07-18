package com.paypal.wallet_service.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.paypal.wallet_service.entity.WalletHold;

public interface WalletHoldRepository extends JpaRepository<WalletHold, Long> {
    Optional<WalletHold> findByHoldReference(String holdReference);

    List<WalletHold> findByStatusAndExpiresAtBefore(String active, LocalDateTime now);
}