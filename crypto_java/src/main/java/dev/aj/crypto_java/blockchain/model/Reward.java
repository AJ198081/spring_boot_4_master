package dev.aj.crypto_java.blockchain.model;

import org.springframework.data.annotation.Id;

import java.time.Instant;

public record Reward(
        @Id Long id,
        double amount,
        Instant whenEarned
) {
}
