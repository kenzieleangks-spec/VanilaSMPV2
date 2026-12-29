package com.vanilasmp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class VanilaSMP extends JavaPlugin {

    private long startTime;
    private RankManager rankManager;
    private QuestManager questManager;
    private HomeManager homeManager;
    private TpaManager tpaManager;
    private BackManager backManager;
    private TabPrefixManager tabPrefixManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        startTime = System.currentTimeMillis();

        rankManager = new RankManager(this);
        questManager = new QuestManager(this);
        homeManager = new HomeManager(this);
        tpaManager = new TpaManager(this);
        backManager = new BackManager();
        tabPrefixManager = new TabPrefixManager(this);

        // Commands
        if (getCommand("stats") != null) getCommand("stats").setExecutor(new StatsCommand(this));
        if (getCommand("top") != null) getCommand("top").setExecutor(new TopCommand(this));
        if (getCommand("ranks") != null) getCommand("ranks").setExecutor(new RanksCommand(this));
        if (getCommand("guide") != null) getCommand("guide").setExecutor(new GuideCommand(this));
        if (getCommand("quest") != null) getCommand("quest").setExecutor(new QuestCommand(this));
        if (getCommand("sethome") != null) getCommand("sethome").setExecutor(new SetHomeCommand(this));
        if (getCommand("home") != null) getCommand("home").setExecutor(new HomeCommand(this));
        if (getCommand("delhome") != null) getCommand("delhome").setExecutor(new DelHomeCommand(this));
        if (getCommand("listhome") != null) getCommand("listhome").setExecutor(new ListHomeCommand(this));
        if (getCommand("back") != null) getCommand("back").setExecutor(new BackCommand(this));
        if (getCommand("tpa") != null) getCommand("tpa").setExecutor(new TpaCommand(this));
        if (getCommand("tpaccept") != null) getCommand("tpaccept").setExecutor(new TpAcceptCommand(this));
        if (getCommand("tpdeny") != null) getCommand("tpdeny").setExecutor(new TpDenyCommand(this));
        if (getCommand("rtp") != null) getCommand("rtp").setExecutor(new RtpCommand(this));
        if (getCommand("spawn") != null) getCommand("spawn").setExecutor(new SpawnCommand(this));
        if (getCommand("setspawn") != null) getCommand("setspawn").setExecutor(new SetSpawnCommand(this));
        if (getCommand("bc") != null) getCommand("bc").setExecutor(new BroadcastCommand(this));

        MsgCommand msgCmd = new MsgCommand(this);
        if (getCommand("msg") != null) getCommand("msg").setExecutor(msgCmd);
        if (getCommand("tell") != null) getCommand("tell").setExecutor(msgCmd);
        if (getCommand("r") != null) getCommand("r").setExecutor(msgCmd);

        // Listeners
        getServer().getPluginManager().registerEvents(new PointsListener(this), this);
        getServer().getPluginManager().registerEvents(new QuestListener(this), this);
        getServer().getPluginManager().registerEvents(new QuestGuiListener(this), this);
        getServer().getPluginManager().registerEvents(new HomeGuiListener(this), this);
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiPluginCheckListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiSpamListener(this), this);
        getServer().getPluginManager().registerEvents(new ChatFormatListener(this), this);
        getServer().getPluginManager().registerEvents(tabPrefixManager, this);
        getServer().getPluginManager().registerEvents(new GuiProtectionListener(), this);
        getServer().getPluginManager().registerEvents(new AntiCheatListener(this), this);

        // TAB updater
        new TabTask(this).runTaskTimer(this, 0L, 20L);

        // Update prefix tiap 5 detik
        getServer().getScheduler().runTaskTimer(this, tabPrefixManager::updateAll, 100L, 100L);

        // ClearLag otomatis (dengan warning Action Bar)
        new ClearlagTask(this).runTaskTimer(this, 20L, 20L);

        if (getCommand("clearlag") != null) {
            getCommand("clearlag").setExecutor((sender, command, label, args) -> {
                for (var world : Bukkit.getWorlds()) {
                    for (var entity : world.getEntities()) {
                        if (entity instanceof org.bukkit.entity.Item) entity.remove();
                    }
                }
                Bukkit.broadcastMessage("§e[ClearLag] §fSemua item di ground telah dibersihkan!");
                sender.sendMessage("§a[VanilaSMP] §fClearLag manual dijalankan!");
                return true;
            });
        }

        // Auto Restart
        if (getConfig().getBoolean("auto_restart.enabled", true)) {
            new AutoRestartTask(this).runTaskTimer(this, 20L, 20L);
        }

        getLogger().info("VanilaSMP V2 enabled! Ranks: " + rankManager.getRanks().size() + " | Quests: " + questManager.getQuests().size());
    }

    public RankManager getRankManager() { return rankManager; }
    public QuestManager getQuestManager() { return questManager; }
    public HomeManager getHomeManager() { return homeManager; }
    public TpaManager getTpaManager() { return tpaManager; }
    public BackManager getBackManager() { return backManager; }
    public TabPrefixManager getTabPrefixManager() { return tabPrefixManager; }

    public String getUptime() {
        long sec = (System.currentTimeMillis() - startTime) / 1000;
        long h = sec / 3600;
        long m = (sec % 3600) / 60;
        long s = sec % 60;
        return String.format("%dh %dm %ds", h, m, s);
    }

    public int getPoints(Player p) {
        return getConfig().getInt("points." + p.getUniqueId(), 0);
    }

    public void addPoints(Player p, int amount) {
        getConfig().set("points." + p.getUniqueId(), getPoints(p) + amount);
        saveConfig();
    }

    // SPWAN SAVE/LOAD
    public Location getSpawnLocation() {
        String worldName = getConfig().getString("spawn.world");
        if (worldName == null) return null;
        World world = Bukkit.getWorld(worldName);
        if (world == null) return null;
        double x = getConfig().getDouble("spawn.x");
        double y = getConfig().getDouble("spawn.y");
        double z = getConfig().getDouble("spawn.z");
        float yaw = (float) getConfig().getDouble("spawn.yaw");
        float pitch = (float) getConfig().getDouble("spawn.pitch");
        return new Location(world, x, y, z, yaw, pitch);
    }

    public void setSpawnLocation(Location loc) {
        getConfig().set("spawn.world", loc.getWorld().getName());
        getConfig().set("spawn.x", loc.getX());
        getConfig().set("spawn.y", loc.getY());
        getConfig().set("spawn.z", loc.getZ());
        getConfig().set("spawn.yaw", loc.getYaw());
        getConfig().set("spawn.pitch", loc.getPitch());
        saveConfig();
    }
}
