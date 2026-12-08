package me.toma198.infection;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DeadlyBlockPlacerStorage {
    // TODO: class is does not follow OCP - use Enums??

    private static final double CLOSE_PROXIMITY = 1;

    // Track all deadly blocks placed by players to track kills by explosives
    private final List<BlockPlacer> tntBlocksPlaced = new ArrayList<>();
    //private final List<EntityPlacer> tntEntities = new ArrayList<>();
    private final List<EntityPlacer> tntMinecartsPlaced = new ArrayList<>();
    private final List<BlockPlacer> dripstonePlaced = new ArrayList<>();

    public List<BlockPlacer> getTntBlocksPlaced() {
        // Return a copy so were not mutating the original list, meaning we should not add/remove
        // to the list outside the class and should only go through the class' method
        return new ArrayList<>(tntBlocksPlaced);
    }

    /*
    public List<EntityPlacer> getTntEntities() {
        return new ArrayList<>(tntEntities);
    }
     */

    public List<EntityPlacer> getTntMinecartPlaced() {
        return new ArrayList<>(tntMinecartsPlaced);
    }

    public List<BlockPlacer> getDripstonePlaced() {
        return new ArrayList<>(dripstonePlaced);
    }

    public void addTnt(BlockPlacer tntPlacer) {
        tntBlocksPlaced.add(tntPlacer);
    }

    public void addTntMinecart(EntityPlacer tntMinecartPlacer) {
        tntMinecartsPlaced.add(tntMinecartPlacer);
    }

    public void addDripstone(BlockPlacer dripstonePlacer) {
        dripstonePlaced.add(dripstonePlacer);
    }

    // Convert a tnt block that is ignited into an entity at the same location the block was placed
    /*
    public void addToEntityList(Location location, Entity tnt, UUID player) {
        for (BlockPlacer blockPlacer : tntBlocksPlaced) {
            if (blockPlacer.getBlock().getLocation().equals(location)) {
                tntEntities.add(new EntityPlacer(tnt, player));
                break;
            }
        }
    }
     */

    public void removeExplosive(Block tnt) {
        for (BlockPlacer blockPlacer : tntBlocksPlaced) {
            if (blockPlacer.equals(tnt)) {
                tntBlocksPlaced.remove(blockPlacer);
                break;
            }
        }
    }

    public void removeExplosive(Entity tntMinecart) {
        for (EntityPlacer entityPlacer : tntMinecartsPlaced) {
            if (entityPlacer.equals(tntMinecart)) {
                tntMinecartsPlaced.remove(tntMinecart);
                break;
            }
        }
    }

    public void removeDripstone(Block dripstone) {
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

    /*
    public UUID responsibleForTnt(Entity tnt) {
        UUID responsible = null;
        for (EntityPlacer tntPlacer : tntEntities) {
            if (tntPlacer.getEntity().equals(tnt)) {
                responsible = tntPlacer.getPlacer();
            }
        }
        return responsible;
    }
     */

    public UUID responsibleForDripstone(Location dripstone) {
        if (dripstone == null) {
            return null;
        }

        UUID responsible = null;
        for (BlockPlacer dripstonePlacer : dripstonePlaced) {
            if (equals(dripstonePlacer.getBlock().getLocation(), dripstone)) {
                responsible = dripstonePlacer.getPlacer();
            }
        }
        return responsible;
    }

    private boolean equals(Location placedBlock, Location deathBlock) {
        // If, when primed, the primed explosive if within a reasonable close range to where an
        // explosive block was placed, it's very likely they are the same block
        double placedBlockX = placedBlock.getX();
        double placedBlockY = placedBlock.getY();
        double placedBlockZ = placedBlock.getZ();

        double deathBlockX = deathBlock.getX();
        double deathBlockY = deathBlock.getY();
        double deathBlockZ = deathBlock.getZ();

        double absX = Math.pow((placedBlockX - deathBlockX), 2);
        double absY = Math.pow((placedBlockY - deathBlockY), 2);
        double absZ = Math.pow((placedBlockZ - deathBlockZ), 2);

        double dist = Math.sqrt(absX + absY + absZ);

        if (Math.abs(dist - 1) <= CLOSE_PROXIMITY) {
            return true;
        }
        return false;
    }
}
