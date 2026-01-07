package ir.JWOOB.afkroom.placeholder;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;

public class AFKPlaceholderExpansion extends PlaceholderExpansion {
    private final AFKRoomPlugin plugin;
    
    public AFKPlaceholderExpansion(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public String getIdentifier() {
        return "afkroom";
    }
    
    @Override
    public String getAuthor() {
        return "JWOOB";
    }
    
    @Override
    public String getVersion() {
        return "2.0.0";
    }
    
    @Override
    public boolean persist() {
        return true;
    }
    
    @Override
    public String onPlaceholderRequest(Player player, String identifier) {
        if (player == null) {
            return "";
        }
        
        if (identifier.equals("coins")) {
            return "0";
        }
        
        if (identifier.equals("isafk")) {
            return plugin.getAfkManager().isAFK(player) ? "Yes" : "No";
        }
        
        return null;
    }
}