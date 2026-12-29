package com.vanilasmp;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class AntiPluginCheckListener implements Listener {

    private final VanilaSMP plugin;

    public AntiPluginCheckListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent e) {
        Player p = e.getPlayer();
        if (p.isOp() || p.hasPermission("vanilasmp.admin")) return;

        String cmd = e.getMessage().trim().toLowerCase().split(" ")[0];

        if (cmd.equals("/plugin") || cmd.equals("/pl")
                || cmd.equals("/plugins") || cmd.equals("/bukkit:pl")
                || cmd.equals("/bukkit:plugin") || cmd.equals("/bukkit:plugins")
                || cmd.equals("/paper:plugins") || cmd.equals("/paper:pl")) {
            e.setCancelled(true);
            p.sendMessage("§c[VanilaSMP] §fKamu tidak punya akses melihat daftar plugin!");
        }
    }
}
