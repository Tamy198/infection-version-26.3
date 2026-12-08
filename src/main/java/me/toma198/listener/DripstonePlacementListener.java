package me.toma198.listener;

import me.toma198.infection.BlockPlacer;
import me.toma198.infection.DeadlyBlockPlacerStorage;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;

import java.util.UUID;

public class DripstonePlacementListener implements Listener {
    // TODO: too similar to respective Explosive classes -> introduce an abstract parent class??

    private final DeadlyBlockPlacerStorage storage;

    public DripstonePlacementListener(DeadlyBlockPlacerStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onBlockPlaced(BlockPlaceEvent event) {
        Block block = event.getBlock();
        Material material = block.getBlockData().getMaterial();

        UUID placer = event.getPlayer().getUniqueId();

        if (material.toString().equals("POINTED_DRIPSTONE")) {
            storage.addDripstone(new BlockPlacer(block, placer));
        }
    }
}
