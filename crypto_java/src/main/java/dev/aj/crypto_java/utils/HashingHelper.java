package dev.aj.crypto_java.utils;

import lombok.RequiredArgsConstructor;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.Security;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class HashingHelper {

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    public static String hash(HashingAlgorithm usingAlgorithm, String... input) {

        try {
            MessageDigest digest = MessageDigest.getInstance(usingAlgorithm.toString());

            Arrays.stream(input)
                    .map(String::getBytes)
                    .forEach(digest::update);

            return HexFormat.of().withUpperCase().formatHex(digest.digest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> getIndividualHashes(HashingAlgorithm usingAlgorithm, String... input) {
        try {
            MessageDigest digest = MessageDigest.getInstance(usingAlgorithm.toString());

            return Arrays.stream(input)
                    .map(String::getBytes)
                    .map(digest::digest)
                    .map(HexFormat.of().withUpperCase()::formatHex)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String findHashLowerThan(HashingAlgorithm usingAlgorithm, String targetHash, String block) {

        if (targetHash == null || block == null) {
            throw new IllegalArgumentException("targetHash and block cannot be null");
        }

        if (targetHash.length() != Integer.parseInt(usingAlgorithm.toString().substring(4)) / 4) {
            throw new IllegalArgumentException("targetHash length must match the length of the hashing algorithm");
        }

        BigInteger targetHashValue = new BigInteger(targetHash, 16);

        Random random = new Random();

        BigInteger blockHashValue = new BigInteger(hash(HashingAlgorithm.SHA256, block), 16);

        while (true) {

            BigInteger adjustedHash = blockHashValue.add(BigInteger.valueOf(random.nextLong()));

            String adjustedHashHex = hash(HashingAlgorithm.SHA256, adjustedHash.toString());

            BigInteger adjustedHashValue = new BigInteger(adjustedHashHex, 16);

            if (adjustedHashValue.compareTo(targetHashValue) < 0) {
                return "0".repeat(targetHash.indexOf("F")).concat(adjustedHashValue.toString(16).toUpperCase(Locale.ROOT));
            }
        }
    }

    public static BigInteger fromHex(String hex) {
        return new BigInteger(hex, 16);
    }

    @RequiredArgsConstructor
    public enum HashingAlgorithm {
        SHA1("SHA-1"),
        SHA256("SHA-256"),
        SHA384("SHA-384"),
        SHA512("SHA-512");

        private final String algorithm;

        @Override
        public String toString() {
            return algorithm;
        }
    }
}
