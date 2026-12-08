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
    public void onDamageEvent(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();

        // Exit if listener picks up tnt minecart as the event entity to avoid errorenous null
        // behaviour with victim.getHealth()
        if (event.getEntity().getType().equals(EntityType.ITEM)) {
            return;
        }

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
