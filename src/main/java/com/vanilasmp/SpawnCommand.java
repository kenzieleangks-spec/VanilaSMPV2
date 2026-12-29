package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public SpawnCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /spawn.");
            return true;
        }

        Location loc = plugin.getSpawnLocation();
        if (loc == null) {
            p.sendMessage("§c[VanilaSMP] §fSpawn belum diset! Minta admin pakai /setspawn.");
            return true;
        }

        p.teleport(loc);
        p.sendMessage("§a[VanilaSMP] §fKamu teleport ke spawn!");
        return true;
    }
}
