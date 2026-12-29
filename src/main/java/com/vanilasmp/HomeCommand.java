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
import java.util.Map;

public class HomeCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public HomeCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open home GUI.");
            return true;
        }

        Map<String, org.bukkit.Location> homes = plugin.getHomeManager().getHomes(p);
        int size = 54;

        Inventory gui = Bukkit.createInventory(null, size, "§8Vanila SMP §7- §fHomes");

        ItemStack glass = borderPane();
        for (int i = 0; i < size; i++) gui.setItem(i, glass);

        if (homes.isEmpty()) {
            gui.setItem(22, item(Material.BARRIER, "§cBelum ada home",
                    "§7Gunakan §e/sethome <nama> §7untuk menyimpan home."));
            p.openInventory(gui);
            return true;
        }

        int[] slots = {10, 12, 14, 16, 19, 21, 23, 25, 28, 30, 32, 34, 37, 39, 41};
        int idx = 0;
        for (var entry : homes.entrySet()) {
            if (idx >= slots.length) break;
            String name = entry.getKey();
            var loc = entry.getValue();

            gui.setItem(slots[idx], item(Material.RED_BED,
                    "§a" + name,
                    "§7World: §f" + loc.getWorld().getName(),
                    "§7X: §f" + (int) loc.getX() + " §7Y: §f" + (int) loc.getY() + " §7Z: §f" + (int) loc.getZ(),
                    "§eClick to teleport!"));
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
