package com.vanilasmp;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetHomeCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public SetHomeCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can set home.");
            return true;
        }

        String name = args.length > 0 ? args[0].toLowerCase() : "home";
        int max = plugin.getHomeManager().getMaxHomes(p);

        if (plugin.getHomeManager().setHome(p, name, p.getLocation())) {
            p.sendMessage("§a[VanilaSMP] §fHome §e" + name + " §fsaved! §7(" + plugin.getHomeManager().getHomes(p).size() + "/" + max + ")");
        } else {
            p.sendMessage("§cBatas home tercapai! Maksimal " + max + " home.");
        }
        return true;
    }
}
