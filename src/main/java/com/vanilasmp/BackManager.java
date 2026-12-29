package com.vanilasmp;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BackManager {

    private final Map<UUID, Location> lastDeath = new HashMap<>();

    public void setLastDeath(Player p, Location loc) {
        lastDeath.put(p.getUniqueId(), loc);
    }

    public Location getLastDeath(Player p) {
        return lastDeath.get(p.getUniqueId());
    }

    public boolean hasLastDeath(Player p) {
        return lastDeath.containsKey(p.getUniqueId());
    }
}
