package com.vanilasmp;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.Map;

public class QuestGuiListener implements Listener {

    private final VanilaSMP plugin;

    public QuestGuiListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player p)) return;

        String title = e.getView().getTitle();
        if (title == null || !title.contains("Quests")) return;

        e.setCancelled(true);

        var item = e.getCurrentItem();
        if (item == null || item.getType() == Material.BLACK_STAINED_GLASS_PANE) return;
        if (!item.hasItemMeta() || !item.getItemMeta().hasDisplayName()) return;

        String name = ChatColor.stripColor(item.getItemMeta().getDisplayName()).trim();

        for (Map<?, ?> q : plugin.getQuestManager().getQuests()) {
            if (String.valueOf(q.get("name")).equalsIgnoreCase(name)) {
                plugin.getQuestManager().claim(p, q);
                break;
            }
        }
    }
}
