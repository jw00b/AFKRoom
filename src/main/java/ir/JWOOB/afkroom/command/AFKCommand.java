package ir.JWOOB.afkroom.command;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class AFKCommand implements CommandExecutor {
    private final AFKRoomPlugin plugin;
    
    public AFKCommand(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("afk.admin")) {
            sender.sendMessage(plugin.getLanguageManager().getMessage("errors.no-permission"));
            return true;
        }
        
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }
        
        switch (args[0].toLowerCase()) {
            case "reload":
                plugin.reload();
                sender.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("admin.reload"));
                break;
                
            case "coins":
                if (args.length < 2) {
                    sender.sendMessage(plugin.getLanguageManager().getMessage("errors.invalid-command"));
                    return true;
                }
                
                Player target = Bukkit.getPlayer(args[1]);
                if (target == null) {
                    sender.sendMessage(plugin.getLanguageManager().getMessage("admin.player-not-found"));
                    return true;
                }
                
                plugin.getAfkEconomy().getBalance(target.getUniqueId()).thenAccept(balance -> {
                    Map<String, String> placeholders = new HashMap<>();
                    placeholders.put("player", target.getName());
                    placeholders.put("coins", String.valueOf(balance));
                    sender.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("admin.coins-check", placeholders));
                });
                break;
                
            case "set":
                if (args.length < 3) {
                    sender.sendMessage(plugin.getLanguageManager().getMessage("errors.invalid-command"));
                    return true;
                }
                
                Player setTarget = Bukkit.getPlayer(args[1]);
                if (setTarget == null) {
                    sender.sendMessage(plugin.getLanguageManager().getMessage("admin.player-not-found"));
                    return true;
                }
                
                try {
                    long amount = Long.parseLong(args[2]);
                    plugin.getAfkEconomy().setBalance(setTarget.getUniqueId(), amount).thenRun(() -> {
                        Map<String, String> placeholders = new HashMap<>();
                        placeholders.put("player", setTarget.getName());
                        placeholders.put("amount", String.valueOf(amount));
                        sender.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("admin.coins-set", placeholders));
                    });
                } catch (NumberFormatException e) {
                    sender.sendMessage(plugin.getLanguageManager().getMessage("admin.invalid-amount"));
                }
                break;
                
            default:
                sendHelp(sender);
                break;
        }
        
        return true;
    }
    
    private void sendHelp(CommandSender sender) {
        sender.sendMessage(plugin.getLanguageManager().getMessage("help.header"));
        sender.sendMessage(plugin.getLanguageManager().getMessage("help.afk-admin"));
        sender.sendMessage(plugin.getLanguageManager().getMessage("help.footer"));
    }
}