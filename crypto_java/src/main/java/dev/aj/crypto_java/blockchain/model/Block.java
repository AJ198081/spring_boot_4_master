package dev.aj.crypto_java.blockchain.model;

import org.apache.commons.collections4.CollectionUtils;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

@NullMarked
public record Block(
       @Id Long id,
        @Nullable String hash,
        String previousHash,
        long timestamp,
        List<Transaction> transactions,
        Long nonce
) {

    public Block {
        if (id < 0) {
            throw new IllegalArgumentException("id must be greater than or equal to 0");
        }

        if (CollectionUtils.isEmpty(transactions)) {
            throw new IllegalArgumentException("transactions must not be empty");
        }

        transactions = List.copyOf(transactions);
    }

    public Block(Long id, @Nullable String hash, String previousHash, List<Transaction> transactions, long nonce) {
        this(id, hash, previousHash, Instant.now().toEpochMilli(), transactions, nonce);
    }

    public Block withNonce(long nonce) {
        return new Block(id, hash, previousHash, timestamp, transactions, nonce);
    }

    public Block withHash(String hash) {
        return new Block(id, hash, previousHash, timestamp, transactions, nonce);
    }

    public String hashString() {
        StringBuilder sb = new StringBuilder();

        sb.append(id);
        sb.append(previousHash);
        sb.append(timestamp);
        sb.append(nonce);
        sb.append(transactions);

        if (!Objects.isNull(hash)) {
            sb.append(hash);
        }

        return sb.toString();
    }

}
