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
import java.util.Map;

public class QuestCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public QuestCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open this GUI.");
            return true;
        }

        plugin.getQuestManager().checkDailyReset(p);

        List<Map<?, ?>> quests = plugin.getQuestManager().getQuests();
        Inventory gui = Bukkit.createInventory(null, 54, "§8Vanila SMP §7- §fQuests");

        ItemStack border = borderPane();
        for (int i = 0; i < 54; i++) gui.setItem(i, border);

        int[] slots = {10,12,14,16, 19,21,23,25, 28,30,32,34, 37,39,41};

        int idx = 0;
        for (Map<?, ?> q : quests) {
            if (idx >= slots.length) break;
            String id = String.valueOf(q.get("id"));
            String name = String.valueOf(q.get("name"));
            String task = String.valueOf(q.get("task"));
            int target = ((Number) q.get("target")).intValue();
            int progress = plugin.getQuestManager().getProgress(p, id);
            boolean claimed = plugin.getQuestManager().isClaimed(p, id);
            boolean done = progress >= target;

            Material icon = done ? (claimed ? Material.LIME_DYE : Material.YELLOW_DYE) : Material.PAPER;
            String status = claimed ? "§aCLAIMED" : (done ? "§eREADY TO CLAIM" : "§7In progress");

            gui.setItem(slots[idx], item(icon,
                    "§6" + name,
                    "§7Task: §f" + task,
                    "§7Progress: §f" + Math.min(progress, target) + "/" + target,
                    "§7Reward: §e" + q.get("reward-points") + " points §7+ §f"
                            + q.get("reward-amount") + "x " + q.get("reward-item"),
                    status,
                    done && !claimed ? "§eClick to claim!" : " "));
            idx++;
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

    private ItemStack item(Material mat, String name, String... lore) {
        ItemStack it = new ItemStack(mat);
        ItemMeta meta = it.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        it.setItemMeta(meta);
        return it;
    }
}
