package com.vanilasmp;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatFormatListener implements Listener {

    private final VanilaSMP plugin;

    public ChatFormatListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent e) {
        Player p = e.getPlayer();

        int points = plugin.getPoints(p);
        var rank = plugin.getRankManager().getRank(points);
        String color = plugin.getConfig().getString("tab.rank_colors." + rank.name, "§7");

        String format = color + "[" + rank.name.toUpperCase() + "] §f(" + p.getName() + "): §7" + e.getMessage();
        e.setFormat(format);
    }
}
