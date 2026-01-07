package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import ir.JWOOB.afkroom.shop.ShopCategory;
import ir.JWOOB.afkroom.shop.ShopItem;
import lombok.Getter;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Getter
public class ShopManager {
    private final AFKRoomPlugin plugin;
    private final Map<String, ShopCategory> categories;
    private final Map<String, ShopItem> items;
    private boolean shopEnabled;
    private boolean useVaultEconomy;
    private String shopTitle;
    private int shopRows;
    
    public ShopManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.categories = new HashMap<>();
        this.items = new HashMap<>();
        loadShop();
    }
    
    private void loadShop() {
        File shopsFolder = new File(plugin.getDataFolder(), "shops");
        if (!shopsFolder.exists()) {
            shopsFolder.mkdirs();
            plugin.saveResource("shops/categories.yml", false);
            plugin.saveResource("shops/items.yml", false);
            plugin.saveResource("shops/permissions.yml", false);
            plugin.saveResource("shops/commands.yml", false);
            plugin.saveResource("shops/boosters.yml", false);
            plugin.saveResource("shops/ranks.yml", false);
            plugin.saveResource("shops/cosmetics.yml", false);
        }
        
        loadCategories();
        loadAllItems();
    }
    
    private void loadCategories() {
        categories.clear();
        File catFile = new File(plugin.getDataFolder(), "shops/categories.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(catFile);
        
        this.shopEnabled = config.getBoolean("enabled", true);
        this.useVaultEconomy = config.getBoolean("use-vault-economy", false);
        
        ConfigurationSection settings = config.getConfigurationSection("settings");
        if (settings != null) {
            this.shopTitle = settings.getString("title", "&6&lAFK Shop");
            this.shopRows = settings.getInt("rows", 6);
        }
        
        ConfigurationSection catSection = config.getConfigurationSection("categories");
        if (catSection == null) return;
        
        for (String key : catSection.getKeys(false)) {
            ConfigurationSection cat = catSection.getConfigurationSection(key);
            if (cat == null || !cat.getBoolean("enabled", true)) continue;
            
            ShopCategory category = new ShopCategory(
                key,
                cat.getString("name", key),
                cat.getInt("slot", 0),
                cat.getString("icon", "CHEST"),
                cat.getStringList("lore"),
                cat.getBoolean("enabled", true)
            );
            
            categories.put(key, category);
        }
    }
    
    private void loadAllItems() {
        items.clear();
        
        loadItemsFromFile("items.yml");
        loadItemsFromFile("permissions.yml");
        loadItemsFromFile("commands.yml");
        loadItemsFromFile("boosters.yml");
        loadItemsFromFile("ranks.yml");
        loadItemsFromFile("cosmetics.yml");
    }
    
    private void loadItemsFromFile(String fileName) {
        File file = new File(plugin.getDataFolder(), "shops/" + fileName);
        if (!file.exists()) return;
        
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);
        
        for (String key : config.getKeys(false)) {
            ConfigurationSection section = config.getConfigurationSection(key);
            if (section == null || !section.getBoolean("enabled", true)) continue;
            
            ShopItem item = new ShopItem(
                key,
                section.getString("category", "items"),
                section.getInt("slot", 0),
                section.getString("material", "STONE"),
                section.getString("name", key),
                section.getStringList("lore"),
                section.getInt("price", 0),
                section.getString("type", "ITEM"),
                section.getString("give"),
                section.getInt("amount", 1),
                section.getString("permission"),
                section.getInt("duration-hours", 0),
                section.getStringList("commands"),
                section.getString("booster-type"),
                section.getInt("stock", -1),
                section.getInt("cooldown-seconds", 0),
                section.getInt("required-rank", 1),
                section.getBoolean("enabled", true)
            );
            
            items.put(key, item);
        }
    }
    
    public void reload() {
        loadShop();
    }
    
    public List<ShopItem> getItemsByCategory(String category) {
        List<ShopItem> result = new ArrayList<>();
        for (ShopItem item : items.values()) {
            if (item.getCategory().equals(category) && item.isEnabled()) {
                result.add(item);
            }
        }
        return result;
    }
    
    public void saveCategory(ShopCategory category) {
        File catFile = new File(plugin.getDataFolder(), "shops/categories.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(catFile);
        
        String path = "categories." + category.getId();
        config.set(path + ".name", category.getName());
        config.set(path + ".slot", category.getSlot());
        config.set(path + ".icon", category.getIcon());
        config.set(path + ".lore", category.getLore());
        config.set(path + ".enabled", category.isEnabled());
        
        try {
            config.save(catFile);
            categories.put(category.getId(), category);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save category: " + e.getMessage());
        }
    }
    
    public void saveItem(ShopItem item, String fileName) {
        File file = new File(plugin.getDataFolder(), "shops/" + fileName);
        FileConfiguration config = YamlConfiguration.loadConfiguration(file);
        
        config.set(item.getId() + ".category", item.getCategory());
        config.set(item.getId() + ".slot", item.getSlot());
        config.set(item.getId() + ".material", item.getMaterial());
        config.set(item.getId() + ".name", item.getName());
        config.set(item.getId() + ".lore", item.getLore());
        config.set(item.getId() + ".price", item.getPrice());
        config.set(item.getId() + ".type", item.getType());
        config.set(item.getId() + ".give", item.getGive());
        config.set(item.getId() + ".amount", item.getAmount());
        config.set(item.getId() + ".permission", item.getPermission());
        config.set(item.getId() + ".duration-hours", item.getDurationHours());
        config.set(item.getId() + ".commands", item.getCommands());
        config.set(item.getId() + ".booster-type", item.getBoosterType());
        config.set(item.getId() + ".stock", item.getStock());
        config.set(item.getId() + ".cooldown-seconds", item.getCooldownSeconds());
        config.set(item.getId() + ".required-rank", item.getRequiredRank());
        config.set(item.getId() + ".enabled", item.isEnabled());
        
        try {
            config.save(file);
            items.put(item.getId(), item);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save item: " + e.getMessage());
        }
    }
    
    public void toggleShop(boolean enabled) {
        this.shopEnabled = enabled;
        File catFile = new File(plugin.getDataFolder(), "shops/categories.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(catFile);
        config.set("enabled", enabled);
        
        try {
            config.save(catFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to toggle shop: " + e.getMessage());
        }
    }
    
    public void toggleVaultEconomy(boolean enabled) {
        this.useVaultEconomy = enabled;
        File catFile = new File(plugin.getDataFolder(), "shops/categories.yml");
        FileConfiguration config = YamlConfiguration.loadConfiguration(catFile);
        config.set("use-vault-economy", enabled);
        
        try {
            config.save(catFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to toggle vault economy: " + e.getMessage());
        }
    }
}