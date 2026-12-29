package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class HomeManager {

    private final VanilaSMP plugin;
    private final Map<UUID, Long> lastHomeUse = new HashMap<>();

    public HomeManager(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    public Map<String, Location> getHomes(Player p) {
        Map<String, Location> result = new HashMap<>();
        String base = "homes." + p.getUniqueId();
        var section = plugin.getConfig().getConfigurationSection(base);
        if (section == null) return result;

        for (String name : section.getKeys(false)) {
            String path = base + "." + name;
            String worldName = plugin.getConfig().getString(path + ".world");
            if (worldName == null) continue;

            World world = Bukkit.getWorld(worldName);
            if (world == null) continue;

            double x = plugin.getConfig().getDouble(path + ".x");
            double y = plugin.getConfig().getDouble(path + ".y");
            double z = plugin.getConfig().getDouble(path + ".z");
            float yaw = (float) plugin.getConfig().getDouble(path + ".yaw");
            float pitch = (float) plugin.getConfig().getDouble(path + ".pitch");

            result.put(name, new Location(world, x, y, z, yaw, pitch));
        }
        return result;
    }

    public boolean setHome(Player p, String name, Location loc) {
        if (loc == null || loc.getWorld() == null) return false;
        Map<String, Location> homes = getHomes(p);

        if (!homes.containsKey(name) && homes.size() >= getMaxHomes(p)) {
            return false;
        }

        String path = "homes." + p.getUniqueId() + "." + name;
        plugin.getConfig().set(path + ".world", loc.getWorld().getName());
        plugin.getConfig().set(path + ".x", loc.getX());
        plugin.getConfig().set(path + ".y", loc.getY());
        plugin.getConfig().set(path + ".z", loc.getZ());
        plugin.getConfig().set(path + ".yaw", loc.getYaw());
        plugin.getConfig().set(path + ".pitch", loc.getPitch());
        plugin.saveConfig();
        return true;
    }

    public boolean deleteHome(Player p, String name) {
        String path = "homes." + p.getUniqueId() + "." + name;
        if (!plugin.getConfig().contains(path)) return false;
        plugin.getConfig().set(path, null);
        plugin.saveConfig();
        return true;
    }

    public int getMaxHomes(Player p) {
        if (p.isOp()) return plugin.getConfig().getInt("home.max_homes_op", 15);
        return plugin.getConfig().getInt("home.max_homes", 15);
    }

    public boolean isOnCooldown(Player p) {
        long cooldownMs = plugin.getConfig().getInt("home.cooldown_seconds", 3) * 1000L;
        long last = lastHomeUse.getOrDefault(p.getUniqueId(), 0L);
        return System.currentTimeMillis() - last < cooldownMs;
    }

    public void setCooldown(Player p) {
        lastHomeUse.put(p.getUniqueId(), System.currentTimeMillis());
    }
}
