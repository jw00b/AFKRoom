package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

public class RankManager {
    private final AFKRoomPlugin plugin;
    private BukkitTask updateTask;
    
    public RankManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void startUpdateTask() {
        int interval = plugin.getConfigManager().getConfig().getInt("ranks.update-interval-minutes", 5) * 1200;
        
        updateTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                updatePlayerRank(player);
            }
        }, interval, interval);
    }
    
    private void updatePlayerRank(Player player) {
    }
    
    public double getPlayerMultiplier(Player player) {
        if (player.hasPermission("afk.premium")) {
            return plugin.getConfigManager().getConfig().getDouble("afk.rewards.premium-multiplier", 2.0);
        }
        if (player.hasPermission("afk.vip")) {
            return plugin.getConfigManager().getConfig().getDouble("afk.rewards.vip-multiplier", 1.5);
        }
        return 1.0;
    }
    
    public void reload() {
    }
    
    public void shutdown() {
        if (updateTask != null) {
            updateTask.cancel();
        }
    }
}