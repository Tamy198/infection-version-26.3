package me.toma198.listener;

import me.toma198.infection.DeadlyBlockPlacerStorage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.TNTPrimeEvent;

public class TntIgnitionListener implements Listener {
    private final DeadlyBlockPlacerStorage storage;

    public TntIgnitionListener(DeadlyBlockPlacerStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onTntIgnition(TNTPrimeEvent event) {
        //storage.addToEntityList(event.getBlock(), event.getPrimingEntity());
    }
}
