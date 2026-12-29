package com.vanilasmp;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class RtpCommand implements CommandExecutor {

    private final VanilaSMP plugin;
    private final Map<UUID, Long> cooldown = new HashMap<>();
    private final Random random = new Random();

    public RtpCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /rtp.");
            return true;
        }

        World world = p.getWorld();
        if (world.getEnvironment() != World.Environment.NORMAL) {
            p.sendMessage("§c[VanilaSMP] §fRTP hanya bisa digunakan di Overworld!");
            return true;
        }

        long cooldownMs = plugin.getConfig().getInt("rtp.cooldown_seconds", 30) * 1000L;
        long last = cooldown.getOrDefault(p.getUniqueId(), 0L);
        if (System.currentTimeMillis() - last < cooldownMs) {
            long remain = (cooldownMs - (System.currentTimeMillis() - last)) / 1000L;
            p.sendMessage("§c[VanilaSMP] §fTunggu §e" + (remain + 1) + " §fdetik sebelum RTP lagi!");
            return true;
        }

        int maxRadius = plugin.getConfig().getInt("rtp.max_radius", 5000);

        Location loc = null;
        for (int i = 0; i < 10; i++) {
            int x = random.nextInt(maxRadius * 2) - maxRadius;
            int z = random.nextInt(maxRadius * 2) - maxRadius;
            int y = world.getHighestBlockYAt(x, z);

            Location test = new Location(world, x + 0.5, y + 1, z + 0.5);
            Material below = world.getBlockAt(x, y, z).getType();

            if (below != Material.WATER && below != Material.LAVA
                    && below != Material.CACTUS && below != Material.MAGMA_BLOCK
                    && test.getBlock().isPassable() && test.clone().add(0, 1, 0).getBlock().isPassable()) {
                loc = test;
                break;
            }
        }

        if (loc == null) {
            p.sendMessage("§c[VanilaSMP] §fGagal mencari lokasi RTP yang aman, coba lagi nanti.");
            return true;
        }

        p.teleport(loc);
        cooldown.put(p.getUniqueId(), System.currentTimeMillis());
        p.sendMessage("§a[VanilaSMP] §fKamu di-teleport ke §e" + loc.getBlockX() + ", " + loc.getBlockZ());
        return true;
    }
}
