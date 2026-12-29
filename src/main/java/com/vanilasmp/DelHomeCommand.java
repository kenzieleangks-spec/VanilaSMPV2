package com.vanilasmp;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class DelHomeCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public DelHomeCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can delete home.");
            return true;
        }

        if (args.length < 1) {
            p.sendMessage("§eUsage: /delhome <nama>");
            return true;
        }

        String name = args[0].toLowerCase();

        if (plugin.getHomeManager().deleteHome(p, name)) {
            p.sendMessage("§a[VanilaSMP] §fHome §e" + name + " §fberhasil dihapus!");
        } else {
            p.sendMessage("§cHome §e" + name + " §ctidak ditemukan!");
        }
        return true;
    }
}
