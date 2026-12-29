package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MsgCommand implements CommandExecutor {

    private final VanilaSMP plugin;
    private final Map<UUID, UUID> lastMessageTo = new HashMap<>();

    public MsgCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use this command.");
            return true;
        }

        if (label.equalsIgnoreCase("r")) {
            if (args.length < 1) {
                p.sendMessage("§eUsage: /r <pesan>");
                return true;
            }
            UUID targetId = lastMessageTo.get(p.getUniqueId());
            if (targetId == null) {
                p.sendMessage("§c[VanilaSMP] §fKamu belum pernah mengirim pesan!");
                return true;
            }
            Player target = Bukkit.getPlayer(targetId);
            if (target == null || !target.isOnline()) {
                p.sendMessage("§cPlayer tujuan sudah offline!");
                return true;
            }
            String message = String.join(" ", args);
            target.sendMessage("§7[§eMSG§7] §f" + p.getName() + " §7-> §f" + target.getName() + "§7: §f" + message);
            p.sendMessage("§7[§eMSG§7] §f" + p.getName() + " §7-> §f" + target.getName() + "§7: §f" + message);
            lastMessageTo.put(target.getUniqueId(), p.getUniqueId());
            return true;
        }

        if (args.length < 2) {
            p.sendMessage("§eUsage: /" + label + " <player> <pesan>");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null || !target.isOnline()) {
            p.sendMessage("§cPlayer §e" + args[0] + " §ctidak ditemukan!");
            return true;
        }

        if (target.equals(p)) {
            p.sendMessage("§cKamu tidak bisa mengirim pesan ke diri sendiri!");
            return true;
        }

        String message = String.join(" ", args).substring(args[0].length()).trim();
        target.sendMessage("§7[§eMSG§7] §f" + p.getName() + " §7-> §f" + target.getName() + "§7: §f" + message);
        p.sendMessage("§7[§eMSG§7] §f" + p.getName() + " §7-> §f" + target.getName() + "§7: §f" + message);

        lastMessageTo.put(p.getUniqueId(), target.getUniqueId());
        lastMessageTo.put(target.getUniqueId(), p.getUniqueId());
        return true;
    }
}
