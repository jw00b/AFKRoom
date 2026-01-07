package ir.JWOOB.afkroom;

import ir.JWOOB.afkroom.command.*;
import ir.JWOOB.afkroom.config.ConfigManager;
import ir.JWOOB.afkroom.config.LanguageManager;
import ir.JWOOB.afkroom.data.DatabaseManager;
import ir.JWOOB.afkroom.economy.AFKEconomy;
import ir.JWOOB.afkroom.listener.*;
import ir.JWOOB.afkroom.manager.*;
import ir.JWOOB.afkroom.placeholder.AFKPlaceholderExpansion;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class AFKRoomPlugin extends JavaPlugin {
    private DatabaseManager databaseManager;
    private ConfigManager configManager;
    private LanguageManager languageManager;
    private ShopManager shopManager;
    private AFKEconomy afkEconomy;
    private AFKManager afkManager;
    private GUIManager guiManager;
    private RankManager rankManager;
    private BoosterManager boosterManager;
    private QuestManager questManager;
    private DailyRewardManager dailyRewardManager;
    private LeaderboardManager leaderboardManager;
    private PartyManager partyManager;
    private AchievementManager achievementManager;
    private AutoSellManager autoSellManager;
    private NotificationManager notificationManager;
    private ContinuousRewardManager continuousRewardManager;
    
    @Override
    public void onEnable() {
        saveDefaultConfig();
        
        this.configManager = new ConfigManager(this);
        this.languageManager = new LanguageManager(this);
        this.shopManager = new ShopManager(this);
        
        this.databaseManager = new DatabaseManager(this);
        this.databaseManager.initialize();
        
        this.afkEconomy = new AFKEconomy(this);
        
        if (configManager.isRanksEnabled()) {
            this.rankManager = new RankManager(this);
        }
        
        if (configManager.isBoostersEnabled()) {
            this.boosterManager = new BoosterManager(this);
        }
        
        if (configManager.isQuestsEnabled()) {
            this.questManager = new QuestManager(this);
        }
        
        if (configManager.isDailyRewardsEnabled()) {
            this.dailyRewardManager = new DailyRewardManager(this);
        }
        
        if (configManager.isLeaderboardEnabled()) {
            this.leaderboardManager = new LeaderboardManager(this);
        }
        
        if (configManager.isPartyEnabled()) {
            this.partyManager = new PartyManager(this);
        }
        
        if (configManager.isAchievementsEnabled()) {
            this.achievementManager = new AchievementManager(this);
        }
        
        if (configManager.isAutoSellEnabled()) {
            this.autoSellManager = new AutoSellManager(this);
        }
        
        if (configManager.isNotificationsEnabled()) {
            this.notificationManager = new NotificationManager(this);
        }
        
        if (configManager.isContinuousRewardsEnabled()) {
            this.continuousRewardManager = new ContinuousRewardManager(this);
        }
        
        if (configManager.isAFKDetectionEnabled()) {
            this.afkManager = new AFKManager(this);
        }
        
        this.guiManager = new GUIManager(this);
        
        registerListeners();
        registerCommands();
        
        if (configManager.isPlaceholdersEnabled() && Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new AFKPlaceholderExpansion(this).register();
        }
        
        if (afkManager != null) {
            this.afkManager.startDetection();
        }
        
        if (rankManager != null) {
            this.rankManager.startUpdateTask();
        }
        
        if (leaderboardManager != null) {
            this.leaderboardManager.startUpdateTask();
        }
        
        if (autoSellManager != null) {
            this.autoSellManager.startAutoSell();
        }
        
        if (continuousRewardManager != null) {
            this.continuousRewardManager.startChecking();
        }
        
        getLogger().info("AFKRoom v2.0.0 by JWOOB enabled successfully!");
        getLogger().info("Database: " + databaseManager.getDatabaseType());
        getLogger().info("Economy: " + (afkEconomy.isUsingVault() ? "Vault" : "Internal"));
        getLogger().info("Enabled features: " + getEnabledFeatures());
    }
    
    @Override
    public void onDisable() {
        if (this.afkManager != null) {
            this.afkManager.shutdown();
        }
        
        if (this.rankManager != null) {
            this.rankManager.shutdown();
        }
        
        if (this.leaderboardManager != null) {
            this.leaderboardManager.shutdown();
        }
        
        if (this.autoSellManager != null) {
            this.autoSellManager.shutdown();
        }
        
        if (this.continuousRewardManager != null) {
            this.continuousRewardManager.shutdown();
        }
        
        if (this.databaseManager != null) {
            this.databaseManager.close();
        }
        
        getLogger().info("AFKRoom disabled successfully!");
    }
    
    private void registerListeners() {
        Bukkit.getPluginManager().registerEvents(new AFKListener(this), this);
        Bukkit.getPluginManager().registerEvents(new GUIListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerQuitListener(this), this);
    }
    
    private void registerCommands() {
        getCommand("afkshop").setExecutor(new AFKShopCommand(this));
        getCommand("afk").setExecutor(new AFKCommand(this));
        getCommand("afkrank").setExecutor(new AFKRankCommand(this));
        getCommand("afkquest").setExecutor(new AFKQuestCommand(this));
        getCommand("afkboost").setExecutor(new AFKBoostCommand(this));
        getCommand("afkconfig").setExecutor(new AFKConfigCommand(this));
        getCommand("afkdaily").setExecutor(new AFKDailyCommand(this));
        getCommand("afkleaderboard").setExecutor(new AFKLeaderboardCommand(this));
    }
    
    public void reload() {
        reloadConfig();
        configManager.reload();
        languageManager.reload();
        shopManager.reload();
        
        if (afkManager != null) {
            afkManager.shutdown();
        }
        
        if (configManager.isAFKDetectionEnabled()) {
            this.afkManager = new AFKManager(this);
            this.afkManager.startDetection();
        }
        
        if (rankManager != null) {
            this.rankManager.reload();
        }
        
        if (boosterManager != null) {
            this.boosterManager.reload();
        }
        
        if (questManager != null) {
            this.questManager.reload();
        }
        
        if (dailyRewardManager != null) {
            this.dailyRewardManager.reload();
        }
        
        if (autoSellManager != null) {
            this.autoSellManager.reload();
        }
        
        if (continuousRewardManager != null) {
            this.continuousRewardManager.reload();
        }
    }
    
    private String getEnabledFeatures() {
        StringBuilder features = new StringBuilder();
        
        if (configManager.isAFKDetectionEnabled()) features.append("AFK-Detection, ");
        if (configManager.isRewardsEnabled()) features.append("Rewards, ");
        if (configManager.isRoomEnabled()) features.append("AFK-Room, ");
        if (configManager.isRanksEnabled()) features.append("Ranks, ");
        if (configManager.isBoostersEnabled()) features.append("Boosters, ");
        if (configManager.isQuestsEnabled()) features.append("Quests, ");
        if (configManager.isDailyRewardsEnabled()) features.append("Daily-Rewards, ");
        if (configManager.isLeaderboardEnabled()) features.append("Leaderboard, ");
        if (configManager.isPartyEnabled()) features.append("Party, ");
        if (configManager.isAchievementsEnabled()) features.append("Achievements, ");
        if (configManager.isAutoSellEnabled()) features.append("Auto-Sell, ");
        if (configManager.isNotificationsEnabled()) features.append("Notifications, ");
        if (configManager.isContinuousRewardsEnabled()) features.append("Continuous-Rewards, ");
        if (configManager.isPlaceholdersEnabled()) features.append("Placeholders");
        
        String result = features.toString();
        if (result.endsWith(", ")) {
            result = result.substring(0, result.length() - 2);
        }
        
        return result.isEmpty() ? "None" : result;
    }
}