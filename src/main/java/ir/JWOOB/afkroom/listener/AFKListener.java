package ir.JWOOB.afkroom.listener;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class AFKListener implements Listener {
    private final AFKRoomPlugin plugin;
    
    public AFKListener(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        plugin.getAfkManager().updateActivity(player);
    }
    
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        plugin.getAfkManager().updateActivity(player);
    }
}