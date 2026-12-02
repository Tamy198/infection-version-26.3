package me.toma198.infection;

import org.bukkit.entity.Entity;

import java.util.UUID;

public class EntityPlacer {
    // TODO: superclass or interface with BlockPlacer (rename to BlockParent)
    // Track the entity responsible for placing a particular entity for placeable entities
    // like tnt minecarts
    private final Entity entity;
    private final UUID placer;

    public EntityPlacer(Entity entity, UUID placer) {
        this.entity = entity;
        this.placer = placer;
    }

    public Entity getEntity() {
        return entity;
    }

    public UUID getPlacer() {
        return placer;
    }

    @Override
    public String toString() {
        return "Entity " + entity + " placed by " + placer;
    }

    @Override
    public boolean equals(Object obj) {
        if (entity == obj) return true;
        if (obj == null) return false;
        if (entity.getClass() != obj.getClass()) return false;
        Entity entity = (Entity) obj;

        return this.entity.getLocation().equals(entity.getLocation());
    }
}
