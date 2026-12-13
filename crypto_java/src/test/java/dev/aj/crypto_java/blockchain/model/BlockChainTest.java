package dev.aj.crypto_java.blockchain.model;

import dev.aj.commons.types.Email;
import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static dev.aj.crypto_java.blockchain.BlockChain.GOLDEN_HASH;
import static dev.aj.crypto_java.blockchain.BlockChain.REWARD;
import static dev.aj.crypto_java.utils.HashingHelper.HashingAlgorithm.SHA256;
import static dev.aj.crypto_java.utils.HashingHelper.fromHex;
import static dev.aj.crypto_java.utils.HashingHelper.hash;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class BlockChainTest {

    @Test
    void testBlockChainCreation() {
        BlockChain blockChain = new BlockChain(123L, Collections.singletonList(new Block(1L, "random-hash", "randome-previous-hash", Collections.emptyList(), 1234342L)));
        assertNotNull(blockChain);
    }

    @Test
    void testBlockChainWithBlock() {
        Block block = new Block(123L, "hash", "previousHash", List.of(new Transaction(123, "AS", "KS", 23)), 123L);
        BlockChain blockChain = new BlockChain(123L, Collections.singletonList(block));
        assertNotNull(blockChain);
    }

    @Nested
    class BlockChainTests {

        static BlockChain blockChain = new BlockChain(1L, Collections.emptyList());

        @Test
        void testBlockChainWithMultipleBlocks() {

            Transaction transaction1 = new Transaction(123, "AS", "KS", 100);
            Transaction transaction2 = new Transaction(124, "KS", "AS", 50);

            long blockId = 125L;

            Block block = new Block(
                    blockId,
                    null,
                    hash(SHA256, "previousHash3"),
                    List.of(transaction1, transaction2),
                    45L);

            Miner miner = new Miner(1L, new Email("abg@hipster.com"), Collections.emptyList());

            miner.mine(blockChain, block);

            assertAll(
                    () -> assertNotNull(blockChain),
                    () -> assertEquals(1, blockChain.getBlocks().size()),
                    () -> assertEquals(blockId, blockChain.getBlocks().getFirst().id()),
                    () -> assertNotNull(blockChain.getBlocks().getFirst().hash()),
                    () -> assertThat(miner.rewards().getFirst().amount())
                            .isInstanceOf(Double.class)
                            .isGreaterThan(0.0)
                            .isEqualTo(REWARD),
                    () -> assertThat(fromHex(hash(SHA256, blockChain.getBlocks().getFirst().hashString())))
                            .asInstanceOf(InstanceOfAssertFactories.BIG_INTEGER)
                            .isLessThan(fromHex(GOLDEN_HASH))
            );

        }

    }


}