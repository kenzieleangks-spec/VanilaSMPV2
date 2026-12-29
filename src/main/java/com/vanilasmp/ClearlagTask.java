package com.vanilasmp;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ClearlagTask extends BukkitRunnable {

    private final VanilaSMP plugin;
    private int remainingSeconds;

    public ClearlagTask(VanilaSMP plugin) {
        this.plugin = plugin;
        this.remainingSeconds = plugin.getConfig().getInt("clearlag.interval_minutes", 20) * 60;
    }

    @Override
    public void run() {
        remainingSeconds--;

        var warnList = plugin.getConfig().getIntegerList("clearlag.warn_seconds");
        if (warnList.contains(remainingSeconds)) {
            String msg = "§c[ClearLag] §fItems akan dibersihkan dalam §e" + remainingSeconds + " §fdetik!";
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.sendActionBar(Component.text(msg));
            }
        }

        if (remainingSeconds <= 0) {
            clear();
            remainingSeconds = plugin.getConfig().getInt("clearlag.interval_minutes", 20) * 60;
        }
    }

    public void clear() {
        int count = 0;
        for (var world : Bukkit.getWorlds()) {
            for (var entity : world.getEntities()) {
                if (entity instanceof Item) {
                    entity.remove();
                    count++;
                }
            }
        }
        String msg = plugin.getConfig().getString("clearlag.message",
                "§e[ClearLag] §fSemua item di ground telah dibersihkan!");
        Bukkit.broadcastMessage(msg + (count > 0 ? " §7(" + count + " items)" : ""));
    }
}
