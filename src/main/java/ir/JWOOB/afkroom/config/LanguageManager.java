package ir.JWOOB.afkroom.config;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class LanguageManager {
    private final AFKRoomPlugin plugin;
    private FileConfiguration langConfig;
    private final Map<String, String> cache;
    
    public LanguageManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.cache = new HashMap<>();
        loadLanguage();
    }
    
    private void loadLanguage() {
        File langFile = new File(plugin.getDataFolder(), "language.yml");
        if (!langFile.exists()) {
            plugin.saveResource("language.yml", false);
        }
        
        this.langConfig = YamlConfiguration.loadConfiguration(langFile);
        cache.clear();
    }
    
    public void reload() {
        loadLanguage();
    }
    
    public String getMessage(String key) {
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        
        String message = langConfig.getString(key);
        if (message == null) {
            message = "&cMissing translation: " + key;
        }
        
        message = ChatColor.translateAlternateColorCodes('&', message);
        cache.put(key, message);
        return message;
    }
    
    public String getMessage(String key, Map<String, String> placeholders) {
        String message = getMessage(key);
        
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            message = message.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        
        return message;
    }
    
    public String getPrefix() {
        return getMessage("prefix");
    }
    
    public String getMessageWithPrefix(String key) {
        return getPrefix() + getMessage(key);
    }
    
    public String getMessageWithPrefix(String key, Map<String, String> placeholders) {
        return getPrefix() + getMessage(key, placeholders);
    }
}