package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AFKManager {
    private final AFKRoomPlugin plugin;
    private final Map<UUID, Long> lastActivity;
    private final Map<UUID, Location> lastLocation;
    private final Map<UUID, Float> lastYaw;
    private final Map<UUID, Float> lastPitch;
    private final Map<UUID, Long> afkStartTime;
    private final Map<UUID, Location> returnLocation;
    private BukkitTask detectionTask;
    private BukkitTask rewardTask;
    
    public AFKManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.lastActivity = new HashMap<>();
        this.lastLocation = new HashMap<>();
        this.lastYaw = new HashMap<>();
        this.lastPitch = new HashMap<>();
        this.afkStartTime = new HashMap<>();
        this.returnLocation = new HashMap<>();
    }
    
    public void startDetection() {
        if (!plugin.getConfigManager().isAFKDetectionEnabled()) {
            return;
        }
        
        int checkInterval = plugin.getConfigManager().getCheckIntervalTicks();
        
        detectionTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                checkPlayerActivity(player);
            }
        }, checkInterval, checkInterval);
        
        if (plugin.getConfigManager().isRewardsEnabled()) {
            rewardTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
                for (UUID uuid : afkStartTime.keySet()) {
                    Player player = Bukkit.getPlayer(uuid);
                    if (player != null && player.isOnline()) {
                        giveAFKReward(player);
                    }
                }
            }, 1200L, 1200L);
        }
    }
    
    private void checkPlayerActivity(Player player) {
        UUID uuid = player.getUniqueId();
        Location currentLoc = player.getLocation();
        
        if (!lastLocation.containsKey(uuid)) {
            lastLocation.put(uuid, currentLoc);
            lastYaw.put(uuid, currentLoc.getYaw());
            lastPitch.put(uuid, currentLoc.getPitch());
            lastActivity.put(uuid, System.currentTimeMillis());
            return;
        }
        
        Location lastLoc = lastLocation.get(uuid);
        double distance = currentLoc.distance(lastLoc);
        
        if (distance > plugin.getConfigManager().getMovementThreshold()) {
            lastActivity.put(uuid, System.currentTimeMillis());
            lastLocation.put(uuid, currentLoc);
            
            if (isAFK(player)) {
                removeAFK(player);
            }
        }
        
        long idleTime = System.currentTimeMillis() - lastActivity.getOrDefault(uuid, System.currentTimeMillis());
        int idleThreshold = plugin.getConfigManager().getIdleTimeSeconds() * 1000;
        
        if (idleTime >= idleThreshold && !isAFK(player)) {
            setAFK(player);
        }
    }
    
    public void setAFK(Player player) {
        UUID uuid = player.getUniqueId();
        afkStartTime.put(uuid, System.currentTimeMillis());
        
        if (plugin.getConfigManager().isRoomEnabled()) {
            returnLocation.put(uuid, player.getLocation());
            teleportToAFKRoom(player);
        }
        
        if (plugin.getContinuousRewardManager() != null) {
            plugin.getContinuousRewardManager().onAFKStart(uuid);
        }
        
        player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("afk.enter"));
    }
    
    public void removeAFK(Player player) {
        UUID uuid = player.getUniqueId();
        afkStartTime.remove(uuid);
        
        if (returnLocation.containsKey(uuid) && plugin.getConfigManager().isRoomEnabled()) {
            player.teleport(returnLocation.get(uuid));
            returnLocation.remove(uuid);
        }
        
        if (plugin.getContinuousRewardManager() != null) {
            plugin.getContinuousRewardManager().onAFKEnd(uuid);
        }
        
        player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("afk.exit"));
    }
    
    private void teleportToAFKRoom(Player player) {
        String worldName = plugin.getConfigManager().getRoomWorldName();
        double x = plugin.getConfigManager().getRoomX();
        double y = plugin.getConfigManager().getRoomY();
        double z = plugin.getConfigManager().getRoomZ();
        float yaw = plugin.getConfigManager().getRoomYaw();
        float pitch = plugin.getConfigManager().getRoomPitch();
        
        Location afkRoom = new Location(Bukkit.getWorld(worldName), x, y, z, yaw, pitch);
        player.teleport(afkRoom);
    }
    
    private void giveAFKReward(Player player) {
        if (!plugin.getConfigManager().isRewardsEnabled()) {
            return;
        }
        
        UUID uuid = player.getUniqueId();
        long afkTime = System.currentTimeMillis() - afkStartTime.get(uuid);
        long afkMinutes = afkTime / 60000;
        
        int maxMinutes = plugin.getConfigManager().getMaxAFKDurationMinutes();
        if (afkMinutes >= maxMinutes) {
            return;
        }
        
        int baseCoins = plugin.getConfigManager().getBaseCoinsPerMinute();
        double multiplier = 1.0;
        
        if (plugin.getRankManager() != null && plugin.getConfigManager().isRanksEnabled()) {
            multiplier = plugin.getRankManager().getPlayerMultiplier(player);
        }
        
        long reward = (long) (baseCoins * multiplier);
        
        plugin.getAfkEconomy().deposit(uuid, reward);
        
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("amount", String.valueOf(reward));
        placeholders.put("total", "0");
        
        player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("rewards.earned", placeholders));
    }
    
    public boolean isAFK(Player player) {
        return afkStartTime.containsKey(player.getUniqueId());
    }
    
    public void updateActivity(Player player) {
        lastActivity.put(player.getUniqueId(), System.currentTimeMillis());
    }
    
    public void shutdown() {
        if (detectionTask != null) {
            detectionTask.cancel();
        }
        if (rewardTask != null) {
            rewardTask.cancel();
        }
        
        for (UUID uuid : afkStartTime.keySet()) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                removeAFK(player);
            }
        }
    }
}