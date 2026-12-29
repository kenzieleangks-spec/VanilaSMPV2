package com.vanilasmp;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AntiSpamListener implements Listener {

    private final VanilaSMP plugin;
    private final Map<UUID, Long> lastChat = new HashMap<>();
    private final Map<UUID, Integer> spamCount = new HashMap<>();

    public AntiSpamListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent e) {
        Player p = e.getPlayer();

        if (p.isOp() || p.hasPermission("vanilasmp.admin")) return;

        long cooldownMs = plugin.getConfig().getInt("chat.cooldown_seconds", 2) * 1000L;
        long now = System.currentTimeMillis();
        long last = lastChat.getOrDefault(p.getUniqueId(), 0L);

        if (now - last < cooldownMs) {
            e.setCancelled(true);
            int count = spamCount.getOrDefault(p.getUniqueId(), 0) + 1;
            spamCount.put(p.getUniqueId(), count);

            int maxSpam = plugin.getConfig().getInt("chat.spam_kick_threshold", 5);
            if (count >= maxSpam) {
                plugin.getServer().getScheduler().runTask(plugin, () ->
                        p.kickPlayer("§c[AntiSpam]\n§fKamu di-kick karena spam chat!"));
                spamCount.remove(p.getUniqueId());
            } else {
                p.sendMessage("§c[VanilaSMP] §fJangan spam chat! (§e" + count + "§f/§e" + maxSpam + "§f)");
            }
            return;
        }

        lastChat.put(p.getUniqueId(), now);
        spamCount.remove(p.getUniqueId());
    }
}
