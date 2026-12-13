package dev.aj.crypto_java.blockchain.model;

import org.apache.commons.collections4.CollectionUtils;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.annotation.Id;

import java.util.LinkedList;
import java.util.List;

@NullMarked
public record BlockChain(
        @Id Long id,
        List<Block> blocks
) {
    public BlockChain {

        if (CollectionUtils.isEmpty(blocks)) {
            blocks = new LinkedList<>();
        } else {
            blocks = new LinkedList<>(blocks);
        }
    }

    public void addBlock(Block block) {
        this.blocks.add(block);
    }

//  Immutable ledger of blocks
    public List<Block> getBlocks() {
        return List.copyOf(this.blocks);
    }

    public int size() {
        return this.blocks.size();
    }
}
