package ir.JWOOB.afkroom.command;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AFKLeaderboardCommand implements CommandExecutor {
    private final AFKRoomPlugin plugin;
    
    public AFKLeaderboardCommand(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(plugin.getLanguageManager().getMessage("errors.player-only"));
            return true;
        }
        
        Player player = (Player) sender;
        
        if (!player.hasPermission("afk.use")) {
            player.sendMessage(plugin.getLanguageManager().getMessage("errors.no-permission"));
            return true;
        }
        
        player.sendMessage(plugin.getLanguageManager().getMessage("leaderboard.header"));
        
        return true;
    }
}