package com.vanilasmp;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TpaManager {

    // target -> pengirim request
    private final Map<UUID, UUID> requests = new HashMap<>();
    private final Map<UUID, Long> cooldown = new HashMap<>();

    private final VanilaSMP plugin;

    public TpaManager(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    public void sendRequest(Player from, Player target) {
        requests.put(target.getUniqueId(), from.getUniqueId());
    }

    public UUID getRequester(Player target) {
        return requests.get(target.getUniqueId());
    }

    public void removeRequest(Player target) {
        requests.remove(target.getUniqueId());
    }

    public boolean hasRequest(Player target) {
        return requests.containsKey(target.getUniqueId());
    }

    public boolean isOnCooldown(Player p) {
        long cooldownMs = plugin.getConfig().getInt("tpa.cooldown_seconds", 3) * 1000L;
        long last = cooldown.getOrDefault(p.getUniqueId(), 0L);
        return System.currentTimeMillis() - last < cooldownMs;
    }

    public void setCooldown(Player p) {
        cooldown.put(p.getUniqueId(), System.currentTimeMillis());
    }
}
