package dev.aj.crypto_java.blockchain.model;

public record Transaction(
        int id,
        String sender,
        String recipient,
        int amount
) {
}
