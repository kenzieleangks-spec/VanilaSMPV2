package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public TpaCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /tpa.");
            return true;
        }

        if (args.length < 1) {
            p.sendMessage("§eUsage: /tpa <player>");
            return true;
        }

        if (plugin.getTpaManager().isOnCooldown(p)) {
            p.sendMessage("§c[VanilaSMP] §fTunggu §e" + plugin.getConfig().getInt("tpa.cooldown_seconds", 3) + " §fdetik sebelum TPA lagi!");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null || !target.isOnline()) {
            p.sendMessage("§cPlayer §e" + args[0] + " §ctidak ditemukan!");
            return true;
        }

        if (target.equals(p)) {
            p.sendMessage("§cKamu tidak bisa TPA ke diri sendiri!");
            return true;
        }

        plugin.getTpaManager().sendRequest(p, target);
        plugin.getTpaManager().setCooldown(p);

        p.sendMessage("§a[VanilaSMP] §fPermintaan TPA dikirim ke §e" + target.getName());
        target.sendMessage("§e[VanilaSMP] §f" + p.getName() + " §fmeminta TPA! Ketik §a/tpaccept §fatau §c/tpdeny");
        return true;
    }
}
