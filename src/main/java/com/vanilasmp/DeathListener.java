package com.vanilasmp;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private final VanilaSMP plugin;

    public DeathListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        // Kalau player mati, kasih pesan aja dulu
        event.getEntity().sendMessage("§cKamu mati! Hati-hati ya!");
    }
}
