package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

public class LeaderboardManager {
    private final AFKRoomPlugin plugin;
    private BukkitTask updateTask;
    
    public LeaderboardManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void startUpdateTask() {
        int interval = plugin.getConfigManager().getConfig().getInt("leaderboard.update-interval-minutes", 10) * 1200;
        
        updateTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            updateLeaderboard();
        }, interval, interval);
    }
    
    private void updateLeaderboard() {
    }
    
    public void shutdown() {
        if (updateTask != null) {
            updateTask.cancel();
        }
    }
}