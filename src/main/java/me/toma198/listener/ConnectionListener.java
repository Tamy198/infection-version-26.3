package me.toma198.listener;

import me.toma198.infection.Game;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConnectionListener implements Listener {
    private final Game gameState;

    public ConnectionListener(Game gameState) {
        this.gameState = gameState;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        gameState.addToPlayers(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        gameState.removeFromPlayers(event.getPlayer().getUniqueId());
    }
}
