package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.List;

public class RanksCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public RanksCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open this GUI.");
            return true;
        }

        int page = 1;
        if (args.length >= 1) {
            try {
                page = Math.max(1, Integer.parseInt(args[0]));
            } catch (Exception ignored) {}
        }

        List<RankManager.Rank> ranks = plugin.getRankManager().getRanks();
        int perPage = 12;
        int start = (page - 1) * perPage;

        Inventory gui = Bukkit.createInventory(null, 54, "§8Vanila SMP §7- §fRanks §7(" + page + ")");

        ItemStack border = borderPane();
        for (int i = 0; i < 54; i++) gui.setItem(i, border);

        int points = plugin.getPoints(p);
        var current = plugin.getRankManager().getRank(points);

        int[] slots = {10,12,14,16, 19,21,23,25, 28,30,32,34};
        int idx = 0;

        for (int i = start; i < ranks.size() && idx < perPage; i++) {
            var r = ranks.get(i);
            String color = plugin.getConfig().getString("tab.rank_colors." + r.name, "§7");
            boolean isCurrent = r.name.equals(current.name);

            gui.setItem(slots[idx], item(
                    isCurrent ? Material.GOLD_BLOCK : Material.PAPER,
                    color + r.name + (isCurrent ? " §7(You)" : ""),
                    "§7Required points: §f" + r.points,
                    isCurrent ? "§aYour current rank!" : "§7Keep grinding!"
            ));
            idx++;
        }

        // Navigasi halaman
        int totalPages = Math.max(1, (int) Math.ceil(ranks.size() / (double) perPage));

        if (page > 1) {
            gui.setItem(45, item(Material.ARROW, "§ePrevious Page", "§7Click to go to page " + (page - 1)));
        }
        if (page < totalPages) {
            gui.setItem(53, item(Material.ARROW, "§eNext Page", "§7Click to go to page " + (page + 1)));
        }

        gui.setItem(49, item(Material.BOOK, "§7Page §f" + page + " §7/ §f" + totalPages,
                "§7Use §e/ranks <page> §7untuk pindah halaman."));

        p.openInventory(gui);
        return true;
    }

    private ItemStack borderPane() {
        ItemStack it = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta meta = it.getItemMeta();
        meta.setDisplayName(" ");
        it.setItemMeta(meta);
        return it;
    }

    private ItemStack item(Material mat, String name, String... lore) {
        ItemStack it = new ItemStack(mat);
        ItemMeta meta = it.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        it.setItemMeta(meta);
        return it;
    }
}
