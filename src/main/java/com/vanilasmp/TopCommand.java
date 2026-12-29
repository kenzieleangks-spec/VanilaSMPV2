package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.*;

public class TopCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public TopCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open this GUI.");
            return true;
        }

        Inventory gui = Bukkit.createInventory(null, 27, "§8Vanila SMP §7- §fTop 10");

        ItemStack border = borderPane();
        for (int i = 0; i < 27; i++) gui.setItem(i, border);

        var section = plugin.getConfig().getConfigurationSection("points");
        Map<String, Integer> map = new HashMap<>();
        if (section != null) {
            for (String key : section.getKeys(false)) {
                map.put(key, section.getInt(key));
            }
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int[] slots = {10, 12, 14, 16, 19, 21, 23, 25, 28, 30};
        int rankNum = 1;

        for (var entry : list) {
            if (rankNum > slots.length) break;

            UUID uuid;
            try {
                uuid = UUID.fromString(entry.getKey());
            } catch (Exception ex) {
                continue;
            }

            OfflinePlayer off = Bukkit.getOfflinePlayer(uuid);
            String name = off.getName() != null ? off.getName() : "Unknown";
            int pts = entry.getValue();
            var rank = plugin.getRankManager().getRank(pts);

            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();
            if (meta != null) {
                meta.setOwningPlayer(off);
                meta.setDisplayName("§6#" + rankNum + " §f" + name);
                meta.setLore(Arrays.asList(
                        "§7Rank: §e" + rank.name,
                        "§7Points: §f" + pts
                ));
                head.setItemMeta(meta);
            }
            gui.setItem(slots[rankNum - 1], head);
            rankNum++;
        }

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
}
