package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class ContinuousRewardManager {
    private final AFKRoomPlugin plugin;
    private final Map<UUID, Long> continuousAFKStart;
    private final Map<UUID, Boolean> rewardClaimed;
    private BukkitTask checkTask;
    
    public ContinuousRewardManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.continuousAFKStart = new HashMap<>();
        this.rewardClaimed = new HashMap<>();
    }
    
    public void startChecking() {
        if (!plugin.getConfigManager().getConfig().getBoolean("continuous-rewards.enabled", false)) {
            return;
        }
        
        long checkInterval = plugin.getConfigManager().getConfig().getLong("continuous-rewards.check-interval-ticks", 1200L);
        
        checkTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (UUID uuid : continuousAFKStart.keySet()) {
                Player player = Bukkit.getPlayer(uuid);
                if (player != null && player.isOnline() && plugin.getAfkManager().isAFK(player)) {
                    checkContinuousReward(player);
                }
            }
        }, checkInterval, checkInterval);
    }
    
    public void onAFKStart(UUID uuid) {
        if (!plugin.getConfigManager().getConfig().getBoolean("continuous-rewards.enabled", false)) {
            return;
        }
        
        continuousAFKStart.put(uuid, System.currentTimeMillis());
        rewardClaimed.put(uuid, false);
    }
    
    public void onAFKEnd(UUID uuid) {
        continuousAFKStart.remove(uuid);
        rewardClaimed.remove(uuid);
    }
    
    private void checkContinuousReward(Player player) {
        UUID uuid = player.getUniqueId();
        
        if (!continuousAFKStart.containsKey(uuid)) {
            return;
        }
        
        if (rewardClaimed.getOrDefault(uuid, false)) {
            return;
        }
        
        long startTime = continuousAFKStart.get(uuid);
        long currentTime = System.currentTimeMillis();
        long afkDuration = currentTime - startTime;
        
        long requiredMinutes = plugin.getConfigManager().getConfig().getLong("continuous-rewards.required-minutes", 300);
        long requiredMillis = requiredMinutes * 60 * 1000;
        
        if (afkDuration >= requiredMillis) {
            giveContinuousReward(player);
            rewardClaimed.put(uuid, true);
        }
    }
    
    private void giveContinuousReward(Player player) {
        UUID uuid = player.getUniqueId();
        long rewardAmount = plugin.getConfigManager().getConfig().getLong("continuous-rewards.reward-amount", 5000);
        
        plugin.getAfkEconomy().deposit(uuid, rewardAmount);
        
        String message = plugin.getLanguageManager().getMessage("continuous-rewards.received")
            .replace("{amount}", String.valueOf(rewardAmount))
            .replace("{minutes}", String.valueOf(plugin.getConfigManager().getConfig().getLong("continuous-rewards.required-minutes", 300)));
        
        player.sendMessage(plugin.getLanguageManager().getPrefix() + message);
        
        if (plugin.getConfigManager().getConfig().getBoolean("continuous-rewards.execute-commands", false)) {
            for (String command : plugin.getConfigManager().getConfig().getStringList("continuous-rewards.commands")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), 
                    command.replace("{player}", player.getName()));
            }
        }
    }
    
    public long getTimeUntilReward(UUID uuid) {
        if (!continuousAFKStart.containsKey(uuid)) {
            return -1;
        }
        
        if (rewardClaimed.getOrDefault(uuid, false)) {
            return 0;
        }
        
        long startTime = continuousAFKStart.get(uuid);
        long currentTime = System.currentTimeMillis();
        long afkDuration = currentTime - startTime;
        
        long requiredMinutes = plugin.getConfigManager().getConfig().getLong("continuous-rewards.required-minutes", 300);
        long requiredMillis = requiredMinutes * 60 * 1000;
        
        return Math.max(0, requiredMillis - afkDuration);
    }
    
    public void shutdown() {
        if (checkTask != null) {
            checkTask.cancel();
        }
        continuousAFKStart.clear();
        rewardClaimed.clear();
    }
    
    public void reload() {
        shutdown();
        startChecking();
    }
}
