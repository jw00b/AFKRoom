package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

public class AutoSellManager {
    private final AFKRoomPlugin plugin;
    private BukkitTask autoSellTask;
    
    public AutoSellManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void startAutoSell() {
        if (!plugin.getConfigManager().isAutoSellEnabled()) {
            return;
        }
        
        int interval = plugin.getConfigManager().getConfig().getInt("auto-sell.interval-minutes", 30) * 1200;
        
        autoSellTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            performAutoSell();
        }, interval, interval);
    }
    
    private void performAutoSell() {
    }
    
    public void reload() {
    }
    
    public void shutdown() {
        if (autoSellTask != null) {
            autoSellTask.cancel();
        }
    }
}