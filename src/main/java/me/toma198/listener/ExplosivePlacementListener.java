package me.toma198.listener;

import me.toma198.infection.BlockPlacer;
import me.toma198.infection.DeadlyBlockPlacerStorage;
import me.toma198.infection.EntityPlacer;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityPlaceEvent;

import java.util.UUID;

public class ExplosivePlacementListener implements Listener {
    private final DeadlyBlockPlacerStorage storage;

    public ExplosivePlacementListener(DeadlyBlockPlacerStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onBlockPlaced(BlockPlaceEvent event) {
        Block block = event.getBlock();
        Material material = block.getBlockData().getMaterial();

        UUID placer = event.getPlayer().getUniqueId();

        if (material.toString().equals("TNT")) {
            BlockPlacer blockPlacer = new BlockPlacer(block, placer);
            storage.addTnt(blockPlacer);
        }
    }

    @EventHandler
    public void onTntMinecartPlacement(EntityPlaceEvent event) {
        Entity entity = event.getEntity();

        EntityPlacer entityPlacer = new EntityPlacer(entity, event.getPlayer().getUniqueId());
        if (entity.getType().equals(EntityType.TNT_MINECART)) {
            storage.addTntMinecart(entityPlacer);
        }

        for (EntityPlacer e : storage.getTntMinecartPlaced()) {
            System.out.println(e);
        }
    }
}
