package me.toma198.infection;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DeadlyBlockPlacerStorage {
    // TODO: class is does not follow OCP - use Enums??

    private static final double CLOSE_PROXIMITY = 0.1;

    // Track all deadly blocks placed by players to track kills by explosives
    private final List<BlockPlacer> tntPlaced = new ArrayList<>();
    private final List<EntityPlacer> tntMinecartsPlaced = new ArrayList<>();
    private final List<BlockPlacer> dripstonePlaced = new ArrayList<>();

    public List<BlockPlacer> getTntPlaced() {
        // Return a copy so were not mutating the original list, meaning we should not add/remove
        // to the list outside the class and should only go through the class' method
        return new ArrayList<>(tntPlaced);
    }

    public List<EntityPlacer> getTntMinecartPlaced() {
        return new ArrayList<>(tntMinecartsPlaced);
    }

    public List<BlockPlacer> getDripstonePlaced() {
        return new ArrayList<>(dripstonePlaced);
    }

    public void addTnt(BlockPlacer tntPlacer) {
        System.out.println("Added tnt to storage list");
        tntPlaced.add(tntPlacer);
    }

    public void addTntMinecart(EntityPlacer tntMinecartPlacer) {
        System.out.println("Added minecart to storage list");
        tntMinecartsPlaced.add(tntMinecartPlacer);
    }

    public void addDripstone(BlockPlacer dripstonePlacer) {
        System.out.println("Added dripstone to storage list");
        dripstonePlaced.add(dripstonePlacer);
    }

    public void removeExplosive(Block tnt) {
        System.out.println("Trying to remove explosives from storage list");
        for (BlockPlacer blockPlacer : tntPlaced) {
            if (blockPlacer.equals(tnt)) {
                tntPlaced.remove(blockPlacer);
                break;
            }
        }
    }

    public void removeExplosive(Entity tntMinecart) {
        System.out.println("Trying to remove explosives from storage list");
        for (EntityPlacer entityPlacer : tntMinecartsPlaced) {
            if (entityPlacer.equals(tntMinecart)) {
                tntMinecartsPlaced.remove(tntMinecart);
                break;
            }
        }
    }

    public void removeDripstone(Block dripstone) {
        System.out.println("Trying to remove dripstone from storage list");
        for (BlockPlacer blockPlacer : dripstonePlaced) {
            if (blockPlacer.equals(dripstone)) {
                dripstonePlaced.remove(blockPlacer);
                break;
            }
        }
    }

    public UUID responsibleForTntMinecart(Entity tntMinecart) {
        UUID responsible = null;
        for (EntityPlacer tntMinecartPlacer : tntMinecartsPlaced) {
            if (tntMinecartPlacer.getEntity().equals(tntMinecart)) {
                responsible = tntMinecartPlacer.getPlacer();
            }
        }
        return responsible;
    }

    public UUID responsibleForDripstone(Block dripstone) {
        if (dripstone == null) {
            return null;
        }

        UUID responsible = null;
        for (BlockPlacer dripstonePlacer : dripstonePlaced) {
            if (dripstonePlacer.getBlock().equals(dripstone)) {
                responsible = dripstonePlacer.getPlacer();
            }
        }
        return responsible;
    }

    private boolean equals(Location deadlyBlock, Location primedBlock) {
        // If, when primed, the primed explosive if within a reasonable close range to where an
        // explosive block was placed, it's very likely they are the same block
        double blockX = deadlyBlock.getX();
        System.out.println(blockX);
        double blockY = deadlyBlock.getY();
        System.out.println(blockY);
        double blockZ = deadlyBlock.getZ();
        System.out.println(blockY);

        double entityX = primedBlock.getX();
        System.out.println(entityX);
        double entityY = primedBlock.getY();
        System.out.println(entityY);
        double entityZ = primedBlock.getZ();
        System.out.println(entityZ);

        double absX = Math.pow((blockX - entityX), 2);
        double absY = Math.pow((blockY - entityY), 2);
        double absZ = Math.pow((blockZ - entityZ), 2);

        double dist = Math.sqrt(absX + absY + absZ);

        // TODO: remove block from BlockPlacer storage

        if (dist <= CLOSE_PROXIMITY) {
            System.out.println("Close");
            return true;
        }
        return false;
    }
}
