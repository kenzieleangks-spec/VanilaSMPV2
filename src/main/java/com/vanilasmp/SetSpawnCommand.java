package com.vanilasmp;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetSpawnCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public SetSpawnCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /setspawn.");
            return true;
        }

        if (!p.isOp() && !p.hasPermission("vanilasmp.admin")) {
            p.sendMessage("§cKamu tidak punya izin untuk /setspawn!");
            return true;
        }

        plugin.setSpawnLocation(p.getLocation());
        p.sendMessage("§a[VanilaSMP] §fSpawn berhasil diset di lokasi kamu!");
        return true;
    }
}
