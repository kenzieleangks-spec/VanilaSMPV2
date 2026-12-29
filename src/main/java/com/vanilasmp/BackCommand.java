package com.vanilasmp;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BackCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public BackCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /back.");
            return true;
        }

        if (!plugin.getBackManager().hasLastDeath(p)) {
            p.sendMessage("§c[VanilaSMP] §fKamu belum pernah mati!");
            return true;
        }

        Location loc = plugin.getBackManager().getLastDeath(p);
        p.teleport(loc);
        p.sendMessage("§a[VanilaSMP] §fKamu teleport ke lokasi terakhir mati!");
        return true;
    }
}
