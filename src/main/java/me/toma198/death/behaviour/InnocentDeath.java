package me.toma198.death.behaviour;

import me.toma198.infection.Game;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.List;

public class InnocentDeath implements DeathObserver {
    private static final double INFECTION_RANGE = 30;

    @Override
    public void onDeathEvent(Player player, Game gameState, Plugin plugin) {
        List<Player> infected = gameState.toPlayerObjectList(gameState.getInfected());

        // Even if infected is empty, the dead player (imposter if infected is empty)
        // shouldn't be innocent/in the innocent list
        if (!gameState.getInnocents().contains(player.getUniqueId())) {
            return;
        }

        // Imposter coordinates
        double impX;
        double impY;
        double impZ;

        // Innocent coordinates
        double X = player.getLocation().getX();
        double Y = player.getLocation().getY();
        double Z = player.getLocation().getZ();

        // Absolute distance squared of imposter to dead player in each dimension
        double absX;
        double absY;
        double absZ;
        double distFromImp;

        // Calculate distance of the player who died to the imposter
        //boolean activateConversion = false;
        for (Player p : infected) {
            // Ensure an infected player doesn't infect themselves
            if (p.equals(player)) {
                System.out.println("Bug with innocents list");
                return;
            }

            impX = p.getLocation().getX();
            impY = p.getLocation().getY();
            impZ = p.getLocation().getZ();

            absX = Math.pow((X - impX), 2);
            absY = Math.pow((Y - impY), 2);
            absZ = Math.pow((Z - impZ), 2);

            distFromImp = Math.sqrt(absX + absY + absZ);

            // if within 30 blocks, player gets infected by the infectious disease which is always
            // contracted from within 30 blocks away from an infected
            if (distFromImp <= INFECTION_RANGE) {
                //activateConversion = true;
                gameState.addToConversionList(player.getUniqueId());
            }
        }

        // else set innocent to dead
        if (!gameState.getConversionList().contains(player.getUniqueId())) {
            //gameState.removeFromInnocents(player.getUniqueId());
            gameState.addToDead(player.getUniqueId());

            // Inform if imposters have won
            if (gameState.getInfected().size() >=
                    gameState.getPlayers().size() - gameState.getDeathList().size()) {
                gameState.infectedWin();
            }
        }

        // Activate a respawn event a tick later
        player.setRespawnLocation(player.getLocation());
        Bukkit.getScheduler().runTaskLater(plugin, () -> player.spigot().respawn(), 1L);
        Bukkit.getScheduler().runTaskLater(plugin, () -> player.closeInventory(), 5L);
    }
}
