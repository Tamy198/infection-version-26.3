package me.toma198.infection;

import org.bukkit.block.Block;

import java.util.UUID;

public class BlockPlacer {
    private final Block block;
    private final UUID placer;

    public BlockPlacer(Block block, UUID placer) {
        this.block = block;
        this.placer = placer;
    }

    public Block getBlock() {
        return block;
    }

    public UUID getPlacer() {
        return placer;
    }

    @Override
    public String toString() {
        return "Block " + block + " placed by " + placer;
    }

    @Override
    public boolean equals(Object obj) {
        if (block == obj) return true;
        if (obj == null) return false;
        if (block.getClass() != obj.getClass()) return false;
        Block block = (Block) obj;

        return this.block.getLocation().equals(block.getLocation());
    }
}
