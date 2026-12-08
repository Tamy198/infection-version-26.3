package me.toma198.listener;

import me.toma198.infection.DeadlyBlockPlacerStorage;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class DripstoneDestroyedListener implements Listener {
    private final DeadlyBlockPlacerStorage storage;

    public DripstoneDestroyedListener(DeadlyBlockPlacerStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onBlockDestroyed(BlockBreakEvent event) {
        Material material = event.getBlock().getBlockData().getMaterial();

        if (material.toString().equals("POINTED_DRIPSTONE")) {
            storage.removeDripstone(event.getBlock());
        }
    }
}
