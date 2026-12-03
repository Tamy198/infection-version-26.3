package me.toma198.listener;

import me.toma198.infection.BlockPlacer;
import me.toma198.infection.DeadlyBlockPlacerStorage;
import me.toma198.infection.EntityPlacer;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ExplosiveDestroyedListener implements Listener {
    private final DeadlyBlockPlacerStorage storage;

    public ExplosiveDestroyedListener(DeadlyBlockPlacerStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onBlockDestroyed(BlockBreakEvent event) {
        Material material = event.getBlock().getBlockData().getMaterial();

        if (material.toString().equals("TNT")) {
            System.out.println("Tnt destroyed");
            storage.removeExplosive(event.getBlock());

            for (BlockPlacer blockPlacer : storage.getTntPlaced()) {
                System.out.println(blockPlacer);
            }
        }
    }

    @EventHandler
    public void onTntMinecartBroken(EntityDamageByEntityEvent event) {
        if (event.getEntityType().equals(EntityType.TNT_MINECART)) {
            if (event.getEntity().isDead()) {
                System.out.println("Tnt minecart destroyed");

                storage.removeExplosive(event.getEntity());

                for (EntityPlacer entityParent : storage.getTntMinecartPlaced()) {
                    System.out.println(entityParent);
                }
            }
        }
    }
}
