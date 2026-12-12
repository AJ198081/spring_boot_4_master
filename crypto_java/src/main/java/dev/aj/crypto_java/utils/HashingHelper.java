package dev.aj.crypto_java.utils;

import lombok.RequiredArgsConstructor;

import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;

public class HashingHelper {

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

    @RequiredArgsConstructor
    public enum HashingAlgorithm {
        SHA1("SHA-1"),
        SHA256("SHA-256"),
        SHA384("SHA-384");

        private final String algorithm;

        @Override
        public String toString() {
            return algorithm;
        }
    }
}
