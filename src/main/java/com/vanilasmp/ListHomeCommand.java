package com.vanilasmp;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ListHomeCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public ListHomeCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can list home.");
            return true;
        }

        var homes = plugin.getHomeManager().getHomes(p);
        int max = plugin.getHomeManager().getMaxHomes(p);

        if (homes.isEmpty()) {
            p.sendMessage("§c[VanilaSMP] §fKamu belum punya home. Gunakan /sethome [nama]");
            return true;
        }

        p.sendMessage("§a[VanilaSMP] §fDaftar Home kamu §7(" + homes.size() + "/" + max + "):");
        for (String name : homes.keySet()) {
            p.sendMessage("§7- §e" + name);
        }
        return true;
    }
}
