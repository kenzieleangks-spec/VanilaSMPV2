package com.vanilasmp;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.FurnaceExtractEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.Map;

public class QuestListener implements Listener {

    private final VanilaSMP plugin;

    public QuestListener(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    private void add(Player p, String type, int amount) {
        for (Map<?, ?> q : plugin.getQuestManager().getQuests()) {
            if (String.valueOf(q.get("type")).equalsIgnoreCase(type)) {
                String id = String.valueOf(q.get("id"));
                if (!plugin.getQuestManager().isClaimed(p, id)) {
                    plugin.getQuestManager().addProgress(p, id, amount);
                }
            }
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        Material type = e.getBlock().getType();
        String name = type.name();

        if (name.endsWith("_LOG")) add(p, "BREAK_LOG", 1);
        else if (name.contains("STONE") || name.contains("COBBLE")
                || name.contains("ORE")) {
            add(p, "BREAK_BLOCK", 1);
        } else if (name.contains("DIRT") || name.contains("SAND")
                || name.contains("GRAVEL")) {
            add(p, "BREAK_DIRT", 1);
        } else if (name.contains("NETHERRACK") || name.contains("NETHER")
                || name.contains("SOUL") || name.contains("QUARTZ")) {
            add(p, "BREAK_NETHER", 1);
        }

        if (type == Material.WHEAT || type == Material.CARROTS
                || type == Material.POTATOES || type == Material.BEETROOTS) {
            add(p, "HARVEST", 1);
        }
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        add(e.getPlayer(), "PLACE_BLOCK", 1);
    }

    @EventHandler
    public void onCraft(CraftItemEvent e) {
        if (e.getWhoClicked() instanceof Player p) add(p, "CRAFT_ITEM", 1);
    }

    @EventHandler
    public void onKill(EntityDeathEvent e) {
        Player killer = e.getEntity().getKiller();
        if (killer != null) {
            add(killer, "KILL_MOB", 1);

            var item = killer.getInventory().getItemInMainHand();
            if (item.getType() == Material.BOW || item.getType() == Material.CROSSBOW) {
                add(killer, "KILL_BOW", 1);
            }
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (e.getFrom().distance(e.getTo()) > 0.05) {
            add(p, "WALK", 1);
        }
    }

    @EventHandler
    public void onFish(PlayerFishEvent e) {
        if (e.getState() == PlayerFishEvent.State.CAUGHT_FISH) {
            add(e.getPlayer(), "FISH", 1);
        }
    }

    @EventHandler
    public void onSmelt(FurnaceExtractEvent e) {
        add(e.getPlayer(), "SMELT", e.getItemAmount());
    }
}
