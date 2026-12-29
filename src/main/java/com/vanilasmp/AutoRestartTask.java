package com.vanilasmp;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class AutoRestartTask extends BukkitRunnable {

    private final VanilaSMP plugin;
    private int remainingSeconds;

    public AutoRestartTask(VanilaSMP plugin) {
        this.plugin = plugin;
        this.remainingSeconds = plugin.getConfig().getInt("auto_restart.interval_hours", 2) * 3600;
    }

    @Override
    public void run() {
        if (!plugin.getConfig().getBoolean("auto_restart.enabled", true)) return;

        remainingSeconds--;

        var warnList = plugin.getConfig().getIntegerList("auto_restart.warn_seconds");
        if (warnList.contains(remainingSeconds)) {
            String msg = "§c[AutoRestart] §fServer akan restart dalam §e" + remainingSeconds + " detik!";
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.sendActionBar(Component.text(msg));
            }
        }

        if (remainingSeconds <= 0) {
            Bukkit.broadcastMessage("§c[AutoRestart] §fServer sedang restart sekarang...");
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "restart");
            cancel();
        }
    }
}
