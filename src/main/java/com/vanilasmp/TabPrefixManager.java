package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class TabPrefixManager implements Listener {

    private final VanilaSMP plugin;

    public TabPrefixManager(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        update(e.getPlayer());
    }

    public void update(Player p) {
        int points = plugin.getPoints(p);
        var rank = plugin.getRankManager().getRank(points);
        String color = plugin.getConfig().getString("tab.rank_colors." + rank.name, "§7");

        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        String teamName = "vsmp_" + rank.name.toLowerCase().replace(" ", "_");
        if (teamName.length() > 16) teamName = teamName.substring(0, 16);

        Team team = board.getTeam(teamName);
        if (team == null) team = board.registerNewTeam(teamName);
        team.setPrefix(color + "[" + rank.name + "] §f");
        team.addEntry(p.getName());
    }

    public void updateAll() {
        for (Player p : Bukkit.getOnlinePlayers()) update(p);
    }
}
