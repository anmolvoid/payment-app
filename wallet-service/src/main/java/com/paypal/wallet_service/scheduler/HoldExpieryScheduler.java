package com.paypal.wallet_service.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.paypal.wallet_service.entity.WalletHold;
import com.paypal.wallet_service.repository.WalletHoldRepository;
import com.paypal.wallet_service.service.WalletService;

@Component
public class HoldExpieryScheduler {

    private final WalletHoldRepository walletHoldRepository;
    private final WalletService walletService;

    public HoldExpieryScheduler(WalletHoldRepository walletHoldRepository, WalletService walletService) {
        this.walletHoldRepository = walletHoldRepository;
        this.walletService = walletService;
    }

    @Scheduled(fixedRateString="${wallet.hold.expiery.scan-rate-ms:60000}")
    public void expieryHolds(){
        LocalDateTime now = LocalDateTime.now();

        // Ensure this method is declared in your WalletHoldRepository interface
        List<WalletHold> expired = walletHoldRepository.findByStatusAndExpiresAtBefore("ACTIVE", now);

        for (WalletHold hold : expired) {
            String ref = hold.getHoldReference();
            try {
                walletService.releaseHold(ref);
                System.out.println("Expired Hold Released: " + ref);
            } catch (Exception e) {
                // FIXED: The print line is now correctly scoped inside the catch curly braces
                System.err.println("Failed to Release Hold " + ref + ": " + e.getMessage());
            }
        }
    }
}