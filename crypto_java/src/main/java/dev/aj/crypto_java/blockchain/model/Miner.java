package dev.aj.crypto_java.blockchain.model;

import dev.aj.commons.types.Email;
import dev.aj.crypto_java.utils.HashingHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.annotation.Id;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static dev.aj.crypto_java.blockchain.BlockChain.GOLDEN_HASH;
import static dev.aj.crypto_java.blockchain.BlockChain.REWARD;
import static dev.aj.crypto_java.utils.HashingHelper.fromHex;

@Slf4j
public record Miner(
        @Id Long id,
        Email email,
        List<Reward> rewards
) {

    public Miner {
        if (CollectionUtils.isEmpty(rewards)) {
            rewards = new ArrayList<>();
        }
    }

    public void mine(BlockChain blockChain, Block block) {

        Random random = new Random();

        while (true) {

            long randomNonce = random.nextLong();

            Block candidateBlock = block.withNonce(randomNonce);

            String blockHash = HashingHelper.hash(HashingHelper.HashingAlgorithm.SHA256, candidateBlock.hashString());

            if (fromHex(blockHash).compareTo(fromHex(GOLDEN_HASH)) < 0) {

                Block validatedBlock = candidateBlock.withHash(blockHash);
                blockChain.addBlock(validatedBlock);
                rewards.add(new Reward(null, REWARD, Instant.now()));

                log.info("Block mined successfully with hash: {}, total rewards: {}",
                        blockHash,
                        rewards.stream()
                                .map(Reward::amount)
                                .reduce(0.0, Double::sum));

                break;
            }
        }
    }

}
