package me.toma198.listener;

import com.destroystokyo.paper.event.player.PlayerJumpEvent;
import me.toma198.infection.Game;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class JumpListener implements Listener {
    private final Game gameState;

    public JumpListener(Game gameState) {
        this.gameState = gameState;
    }

    @EventHandler
    public void onJump(PlayerJumpEvent event) {
        // Prevent movement when being infected
        Player player = event.getPlayer();
        if (gameState.getConversionList().contains(player.getUniqueId())) {
            event.setCancelled(true);
        }
    }
}
