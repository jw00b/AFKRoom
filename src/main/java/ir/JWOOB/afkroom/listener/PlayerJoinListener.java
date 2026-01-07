package ir.JWOOB.afkroom.listener;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {
    private final AFKRoomPlugin plugin;
    
    public PlayerJoinListener(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        plugin.getDatabaseManager().getCoins(event.getPlayer().getUniqueId());
    }
}