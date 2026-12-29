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

public class GuideCommand implements CommandExecutor {

    private final VanilaSMP plugin;

    public GuideCommand(VanilaSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can open this GUI.");
            return true;
        }

        Inventory gui = Bukkit.createInventory(null, 27, "§8Vanila SMP §7- §fGuide");

        ItemStack border = borderPane();
        for (int i = 0; i < 27; i++) gui.setItem(i, border);

        gui.setItem(10, item(Material.BOOK, "§6Welcome to Vanila SMP",
                "§7Server Vanila murni tanpa economy.",
                "§7No P2W, No Store, murni survival & mabar!"));

        gui.setItem(12, item(Material.IRON_SWORD, "§cMain Commands",
                "§7/stats §f- Statistik kamu",
                "§7/top §f- Leaderboard Top 10",
                "§7/ranks [page] §f- Daftar 100 rank",
                "§7/quest §f- Misi harian & reward",
                "§7/guide §f- Buka panduan ini"));

        gui.setItem(14, item(Material.RED_BED, "§aHome System",
                "§7/sethome <nama> §f- Simpan home (max 15)",
                "§7/home §f- Buka GUI home",
                "§7/delhome <nama> §f- Hapus home",
                "§7/listhome §f- Daftar home",
                "§7Cooldown: 3 detik"));

        gui.setItem(16, item(Material.ENDER_PEARL, "§dTeleport Commands",
                "§7/tpa <player> §f- Minta TPA",
                "§7/tpaccept §f- Terima TPA",
                "§7/tpdeny §f- Tolak TPA",
                "§7/back §f- Balik ke lokasi mati",
                "§7/rtp §f- Random teleport (Overworld)",
                "§7/spawn §f- Teleport ke spawn"));

        gui.setItem(19, item(Material.PAPER, "§eSosial & Info",
                "§7/bc <pesan> §f- Broadcast ke layar (OP)",
                "§7/msg <player> <pesan> §f- Private chat",
                "§7/tell <player> <pesan> §f- Alias /msg",
                "§7/r <pesan> §f- Balas pesan terakhir"));

        gui.setItem(21, item(Material.TORCH, "§6Tips & Motivasi",
                "§7Klaim quest tiap hari buat reward.",
                "§7Jangan menyerah bangun base!",
                "§7Server ini Vanila murni, nikmati prosesnya!"));

        gui.setItem(23, item(Material.BARRIER, "§cRules",
                "§7- No cheat / xray",
                "§7- No griefing",
                "§7- No spam chat",
                "§7- Main adil & seru!"));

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
