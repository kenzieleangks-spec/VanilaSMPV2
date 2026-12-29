package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TabTask extends BukkitRunnable {

    private final VanilaSMP plugin;

    public TabTask(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        String header = plugin.getConfig().getString("tab.header", "§6§lVanila SMP");
        String format = plugin.getConfig().getString("tab.footer_format",
                "§7Uptime: §f%uptime% §8| §7Playtime: §f%playtime% §8| §7Rank: §e%rank% §7(%percent%%)");

        for (Player p : Bukkit.getOnlinePlayers()) {
            int points = plugin.getPoints(p);
            var rank = plugin.getRankManager().getRank(points);
            int percent = plugin.getRankManager().getProgressPercent(points);

            String footer = format
                    .replace("%uptime%", plugin.getUptime())
                    .replace("%playtime%", String.format("%.2fh", p.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0))
                    .replace("%rank%", rank.name)
                    .replace("%percent%", String.valueOf(percent));

            p.setPlayerListHeaderFooter(header, footer);
        }
    }
}
