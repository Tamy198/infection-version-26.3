package me.toma198.listener;

import me.toma198.infection.DeadlyBlockPlacerStorage;
import me.toma198.infection.Game;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.UUID;

public class KillListener implements Listener {
    private final Game gameState;
    private final DeadlyBlockPlacerStorage storage;

    public KillListener(Game gameState, DeadlyBlockPlacerStorage storage) {
        this.gameState = gameState;
        this.storage = storage;
    }

    @EventHandler
    public void onKill(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();

        if (event.getEntityType().equals(EntityType.TNT_MINECART)) {
            Player victim = Bukkit.getPlayer(event.getEntity().getUniqueId());

            boolean victimDeath = (victim.getHealth() - event.getDamage()) <= 0;

            UUID responsiblePlayer = null;
            if (attacker.getType().equals(EntityType.TNT_MINECART)) {
                responsiblePlayer = storage.responsibleForTntMinecart(attacker);
            }

            if (victimDeath && responsiblePlayer != null
                    && gameState.getInfected().contains(responsiblePlayer)) {
                gameState.addToConversionList(victim.getUniqueId());
            }
        }
    }
}
