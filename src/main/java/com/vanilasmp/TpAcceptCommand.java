package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TpAcceptCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public TpAcceptCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /tpaccept.");
            return true;
        }

        if (!plugin.getTpaManager().hasRequest(p)) {
            p.sendMessage("§c[VanilaSMP] §fKamu tidak punya permintaan TPA!");
            return true;
        }

        UUID requesterId = plugin.getTpaManager().getRequester(p);
        Player requester = Bukkit.getPlayer(requesterId);

        if (requester == null || !requester.isOnline()) {
            p.sendMessage("§cPengirim TPA sudah offline!");
            plugin.getTpaManager().removeRequest(p);
            return true;
        }

        requester.teleport(p.getLocation());
        requester.sendMessage("§a[VanilaSMP] §fTPA diterima! Kamu diteleport ke §e" + p.getName());
        p.sendMessage("§a[VanilaSMP] §fKamu menerima TPA dari §e" + requester.getName());
        plugin.getTpaManager().removeRequest(p);
        return true;
    }
}
