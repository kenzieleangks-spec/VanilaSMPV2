package com.vanilasmp;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class QuestManager {

    private final VanilaSMP plugin;

    public QuestManager(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    public List<Map<?, ?>> getQuests() {
        return plugin.getConfig().getMapList("quests.daily");
    }

    public void checkDailyReset(Player p) {
        String path = "quest_reset." + p.getUniqueId();
        String today = LocalDate.now().toString();
        String last = plugin.getConfig().getString(path, "");

        if (!today.equals(last)) {
            var base = plugin.getConfig().getConfigurationSection("quest_progress." + p.getUniqueId());
            if (base != null) {
                for (String key : base.getKeys(false)) {
                    plugin.getConfig().set("quest_progress." + p.getUniqueId() + "." + key, 0);
                }
            }
            var claimed = plugin.getConfig().getConfigurationSection("quest_claimed." + p.getUniqueId());
            if (claimed != null) {
                for (String key : claimed.getKeys(false)) {
                    plugin.getConfig().set("quest_claimed." + p.getUniqueId() + "." + key, false);
                }
            }
            plugin.getConfig().set(path, today);
            plugin.saveConfig();
        }
    }

    public int getProgress(Player p, String questId) {
        return plugin.getConfig().getInt("quest_progress." + p.getUniqueId() + "." + questId, 0);
    }

    public void setProgress(Player p, String questId, int value) {
        plugin.getConfig().set("quest_progress." + p.getUniqueId() + "." + questId, value);
        plugin.saveConfig();
    }

    public void addProgress(Player p, String questId, int amount) {
        setProgress(p, questId, getProgress(p, questId) + amount);
    }

    public boolean isClaimed(Player p, String questId) {
        return plugin.getConfig().getBoolean("quest_claimed." + p.getUniqueId() + "." + questId, false);
    }

    public void setClaimed(Player p, String questId) {
        plugin.getConfig().set("quest_claimed." + p.getUniqueId() + "." + questId, true);
        plugin.saveConfig();
    }

    public void claim(Player p, Map<?, ?> quest) {
        String id = String.valueOf(quest.get("id"));
        if (isClaimed(p, id)) {
            p.sendMessage("§cQuest ini sudah kamu klaim!");
            return;
        }

        int target = ((Number) quest.get("target")).intValue();
        int progress = getProgress(p, id);
        if (progress < target) {
            p.sendMessage("§cProgress belum cukup! (" + progress + "/" + target + ")");
            return;
        }

        int points = ((Number) quest.get("reward-points")).intValue();
        String itemName = String.valueOf(quest.get("reward-item"));
        int amount = ((Number) quest.get("reward-amount")).intValue();

        Material mat = Material.matchMaterial(itemName);
        if (mat != null) {
            p.getInventory().addItem(new ItemStack(mat, amount));
        }

        plugin.addPoints(p, points);
        setClaimed(p, id);
        p.sendMessage("§a[VanilaSMP] §fQuest §e" + quest.get("name") + " §fberhasil diklaim!");
    }
}
