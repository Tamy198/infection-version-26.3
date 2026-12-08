package me.toma198.infection;

import me.toma198.death.behaviour.InfectedDeath;
import me.toma198.death.behaviour.InnocentDeath;
import me.toma198.commands.InfectionCommand;
import me.toma198.listener.*;
import me.toma198.respawn.behaviour.Conversion;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class Infection extends JavaPlugin {
    @Override
    public void onEnable() {
        // Plugin startup logic
        System.out.println("Hiiii!!!");

        DeadlyBlockPlacerStorage storage = new DeadlyBlockPlacerStorage();
        Game gameState = new Game(storage);

        registerCommand("infection", List.of("i"), new InfectionCommand(this, gameState));

        //DeathListener deathListener = new DeathListener(gameState, this);
        DeathListener deathListener = new DeathListener(gameState, this, storage);

        // Infected death should run before innocent death as conversion could switch innocent
        // to infected and then death will run twice, defeating the purpose of decoupling
        InfectedDeath infectedDeath = new InfectedDeath();
        deathListener.addDeathObserver(infectedDeath);

        InnocentDeath innocentDeath = new InnocentDeath();
        deathListener.addDeathObserver(innocentDeath);

        RespawnListener respawnListener = new RespawnListener(gameState, this);

        Conversion conversion = new Conversion();
        respawnListener.addRespawnObserver(conversion);

        // Register listeners
        getServer().getPluginManager().registerEvents(new ConnectionListener(gameState), this);
        getServer().getPluginManager().registerEvents(deathListener, this);
        getServer().getPluginManager().registerEvents(respawnListener, this);
        getServer().getPluginManager().registerEvents(new JumpListener(gameState), this);
        getServer().getPluginManager().registerEvents(new MovementListener(gameState), this);
        getServer().getPluginManager().registerEvents(new KillListener(gameState, storage), this);
        getServer().getPluginManager().registerEvents(new ExplosiveDestroyedListener(storage), this);
        getServer().getPluginManager().registerEvents(new ExplosivePlacementListener(storage), this);
        getServer().getPluginManager().registerEvents(new DripstoneDestroyedListener(storage), this);
        getServer().getPluginManager().registerEvents(new DripstonePlacementListener(storage), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        System.out.println("Byeeee!!!");
    }
}
