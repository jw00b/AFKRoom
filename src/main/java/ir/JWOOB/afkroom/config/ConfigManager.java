package ir.JWOOB.afkroom.config;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;

@Getter
public class ConfigManager {
    private final AFKRoomPlugin plugin;
    private FileConfiguration config;
    
    public ConfigManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }
    
    public void reload() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }
    
    public boolean isAFKDetectionEnabled() {
        return config.getBoolean("afk.detection.enabled", true);
    }
    
    public int getIdleTimeSeconds() {
        return config.getInt("afk.detection.idle-time-seconds", 300);
    }
    
    public int getCheckIntervalTicks() {
        return config.getInt("afk.detection.check-interval-ticks", 40);
    }
    
    public double getMovementThreshold() {
        return config.getDouble("afk.detection.movement-threshold", 0.1);
    }
    
    public boolean isRewardsEnabled() {
        return config.getBoolean("afk.rewards.enabled", true);
    }
    
    public int getBaseCoinsPerMinute() {
        return config.getInt("afk.rewards.base-coins-per-minute", 10);
    }
    
    public int getMaxAFKDurationMinutes() {
        return config.getInt("afk.rewards.max-afk-duration-minutes", 120);
    }
    
    public boolean isAntiAbuseEnabled() {
        return config.getBoolean("afk.anti-abuse.enabled", true);
    }
    
    public boolean isRoomEnabled() {
        return config.getBoolean("afk.room.enabled", true);
    }
    
    public String getRoomWorldName() {
        return config.getString("afk.room.world-name", "world");
    }
    
    public double getRoomX() {
        return config.getDouble("afk.room.location.x", 0);
    }
    
    public double getRoomY() {
        return config.getDouble("afk.room.location.y", 100);
    }
    
    public double getRoomZ() {
        return config.getDouble("afk.room.location.z", 0);
    }
    
    public float getRoomYaw() {
        return (float) config.getDouble("afk.room.location.yaw", 0);
    }
    
    public float getRoomPitch() {
        return (float) config.getDouble("afk.room.location.pitch", 0);
    }
    
    public boolean isGodmodeEnabled() {
        return config.getBoolean("afk.room.enable-godmode", true);
    }
    
    public boolean isInventoryFrozen() {
        return config.getBoolean("afk.room.freeze-inventory", true);
    }
    
    public String getDatabaseType() {
        return config.getString("database.type", "SQLITE").toUpperCase();
    }
    
    public String getMySQLHost() {
        return config.getString("database.mysql.host", "localhost");
    }
    
    public int getMySQLPort() {
        return config.getInt("database.mysql.port", 3306);
    }
    
    public String getMySQLDatabase() {
        return config.getString("database.mysql.database", "afkroom");
    }
    
    public String getMySQLUsername() {
        return config.getString("database.mysql.username", "root");
    }
    
    public String getMySQLPassword() {
        return config.getString("database.mysql.password", "password");
    }
    
    public int getMySQLPoolSize() {
        return config.getInt("database.mysql.pool-size", 10);
    }
    
    public String getSQLiteFile() {
        return config.getString("database.sqlite.file", "afkdata.db");
    }
    
    public boolean isRanksEnabled() {
        return config.getBoolean("ranks.enabled", true);
    }
    
    public boolean isBoostersEnabled() {
        return config.getBoolean("boosters.enabled", true);
    }
    
    public boolean isQuestsEnabled() {
        return config.getBoolean("quests.enabled", true);
    }
    
    public boolean isDailyRewardsEnabled() {
        return config.getBoolean("daily-rewards.enabled", true);
    }
    
    public boolean isLeaderboardEnabled() {
        return config.getBoolean("leaderboard.enabled", true);
    }
    
    public boolean isPartyEnabled() {
        return config.getBoolean("party.enabled", true);
    }
    
    public boolean isAchievementsEnabled() {
        return config.getBoolean("achievements.enabled", true);
    }
    
    public boolean isAutoSellEnabled() {
        return config.getBoolean("auto-sell.enabled", true);
    }
    
    public boolean isNotificationsEnabled() {
        return config.getBoolean("notifications.enabled", true);
    }
    
    public boolean isContinuousRewardsEnabled() {
        return config.getBoolean("continuous-rewards.enabled", false);
    }
    
    public boolean isPlaceholdersEnabled() {
        return config.getBoolean("placeholders.enabled", true);
    }
    
    public boolean isDebugMode() {
        return config.getBoolean("settings.debug-mode", false);
    }
}