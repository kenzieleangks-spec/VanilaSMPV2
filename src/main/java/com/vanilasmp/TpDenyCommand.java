package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TpDenyCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public TpDenyCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /tpdeny.");
            return true;
        }

        if (!plugin.getTpaManager().hasRequest(p)) {
            p.sendMessage("§c[VanilaSMP] §fKamu tidak punya permintaan TPA!");
            return true;
        }

        UUID requesterId = plugin.getTpaManager().getRequester(p);
        Player requester = Bukkit.getPlayer(requesterId);

        if (requester != null && requester.isOnline()) {
            requester.sendMessage("§c[VanilaSMP] §fPermintaan TPA kamu ditolak oleh §e" + p.getName());
        }

        p.sendMessage("§c[VanilaSMP] §fKamu menolak permintaan TPA.");
        plugin.getTpaManager().removeRequest(p);
        return true;
    }
}
