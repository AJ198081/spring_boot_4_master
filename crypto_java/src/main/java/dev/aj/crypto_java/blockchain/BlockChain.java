package dev.aj.crypto_java.blockchain;

import dev.aj.crypto_java.utils.HashingHelper;

public enum BlockChain {

    ;

    public static final int DIFFICULTY = 6;
    public static final double TRANSACTION_FEE_RATE = 0.01;
    public static final double REWARD = DIFFICULTY * TRANSACTION_FEE_RATE;
    public static final HashingHelper.HashingAlgorithm DEFAULT_ALGORITHM = HashingHelper.HashingAlgorithm.SHA256;
    public static final String GENESIS_HASH = "0".repeat(Integer.parseInt(DEFAULT_ALGORITHM.toString()
            .substring(DEFAULT_ALGORITHM.toString().indexOf("-") + 1)) / 4);

    public static final String GOLDEN_HASH = "0".repeat(DIFFICULTY)
            .concat("F".repeat(Integer.parseInt(DEFAULT_ALGORITHM.toString()
                    .substring(DEFAULT_ALGORITHM.toString().indexOf("-") + 1))));
}
