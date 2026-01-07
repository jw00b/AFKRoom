package ir.JWOOB.afkroom.listener;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerQuitListener implements Listener {
    private final AFKRoomPlugin plugin;
    
    public PlayerQuitListener(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        
        if (plugin.getAfkManager().isAFK(player)) {
            plugin.getAfkManager().removeAFK(player);
        }
        
        plugin.getGuiManager().clearCategory(player);
    }
}