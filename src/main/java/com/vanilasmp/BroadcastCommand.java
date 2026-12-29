package com.vanilasmp;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.time.Duration;

public class BroadcastCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public BroadcastCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length < 1) {
            sender.sendMessage("§eUsage: /bc <pesan>");
            return true;
        }

        String message = String.join(" ", args);
        Component title = Component.text("§6§l[Broadcast]");
        Component subtitle = Component.text("§f" + message);

        Title.Times times = Title.Times.times(
                Duration.ofMillis(500),
                Duration.ofSeconds(3),
                Duration.ofMillis(500)
        );

        Title fullTitle = Title.title(title, subtitle, times);

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.showTitle(fullTitle);
            p.sendMessage("§6§l[Broadcast] §f" + message);
        }

        sender.sendMessage("§a[VanilaSMP] §fBroadcast terkirim ke layar semua pemain!");
        return true;
    }
}
