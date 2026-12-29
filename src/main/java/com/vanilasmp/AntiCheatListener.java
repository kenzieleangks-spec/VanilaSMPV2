package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AntiCheatListener implements Listener {

    private final VanilaSMP plugin;
    private final Map<UUID, Integer> flyTicks = new HashMap<>();

    public AntiCheatListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        if (!plugin.getConfig().getBoolean("anticheat.enabled", true)) return;

        Player p = e.getPlayer();
        if (p.isOp() || p.hasPermission("vanilasmp.admin")) return;
        if (p.isFlying() || p.isGliding() || p.isInsideVehicle()) return;

        double dx = e.getTo().getX() - e.getFrom().getX();
        double dy = e.getTo().getY() - e.getFrom().getY();
        double dz = e.getTo().getZ() - e.getFrom().getZ();
        double dist = Math.sqrt(dx * dx + dz * dz);

        double maxSpeed = plugin.getConfig().getDouble("anticheat.max_speed", 0.8);
        if (dist > maxSpeed) {
            e.setTo(e.getFrom());
            kickCheater(p, "Speed/Fly detected");
            return;
        }

        if (dy > 0.5 && !p.isOnGround() && !p.isFlying()) {
            flyTicks.put(p.getUniqueId(), flyTicks.getOrDefault(p.getUniqueId(), 0) + 1);
            int maxTicks = plugin.getConfig().getInt("anticheat.max_fly_seconds", 5) * 20;
            if (flyTicks.get(p.getUniqueId()) > maxTicks) {
                e.setTo(e.getFrom());
                kickCheater(p, "Fly detected");
            }
        } else {
            flyTicks.remove(p.getUniqueId());
        }
    }

    private void kickCheater(Player p, String reason) {
        if (!plugin.getConfig().getBoolean("anticheat.auto_kick", true)) return;

        String broadcast = "§c[AntiCheat] §f" + p.getName() + " §ctelah di-kick karena §e" + reason + "§c!";
        Bukkit.broadcastMessage(broadcast);
        plugin.getLogger().warning("[AntiCheat] " + p.getName() + " kicked: " + reason);

        p.kickPlayer("§c[AntiCheat]\n§fKamu di-kick karena: §e" + reason
                + "\n§7Jika ini kesalahan, hubungi admin.");
    }
}
