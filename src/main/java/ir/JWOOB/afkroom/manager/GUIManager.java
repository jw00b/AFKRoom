package ir.JWOOB.afkroom.manager;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import ir.JWOOB.afkroom.shop.ShopCategory;
import ir.JWOOB.afkroom.shop.ShopItem;
import com.cryptomorin.xseries.XMaterial;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

public class GUIManager {
    private final AFKRoomPlugin plugin;
    private final Map<UUID, String> currentCategory;
    private final Map<UUID, String> currentMenu;
    
    public GUIManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.currentCategory = new HashMap<>();
        this.currentMenu = new HashMap<>();
    }
    
    public void openShopMenu(Player player) {
        if (!plugin.getShopManager().isShopEnabled()) {
            player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("shop.disabled"));
            return;
        }
        
        String title = ChatColor.translateAlternateColorCodes('&', plugin.getShopManager().getShopTitle());
        int rows = plugin.getShopManager().getShopRows();
        
        Inventory inv = Bukkit.createInventory(null, rows * 9, title);
        
        for (ShopCategory category : plugin.getShopManager().getCategories().values()) {
            if (category.isEnabled()) {
                ItemStack item = createCategoryItem(category);
                inv.setItem(category.getSlot(), item);
            }
        }
        
        currentMenu.put(player.getUniqueId(), "shop_main");
        player.openInventory(inv);
    }
    
    public void openCategoryMenu(Player player, String categoryId) {
        currentCategory.put(player.getUniqueId(), categoryId);
        
        String title = ChatColor.translateAlternateColorCodes('&', plugin.getShopManager().getShopTitle());
        Inventory inv = Bukkit.createInventory(null, 54, title);
        
        List<ShopItem> items = plugin.getShopManager().getItemsByCategory(categoryId);
        
        for (ShopItem shopItem : items) {
            ItemStack item = createShopItem(shopItem, player);
            inv.setItem(shopItem.getSlot(), item);
        }
        
        ItemStack backButton = XMaterial.matchXMaterial("ARROW").map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.ARROW));
        ItemMeta backMeta = backButton.getItemMeta();
        if (backMeta != null) {
            backMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&c&lBack"));
            backButton.setItemMeta(backMeta);
        }
        inv.setItem(49, backButton);
        
        currentMenu.put(player.getUniqueId(), "shop_category");
        player.openInventory(inv);
    }
    
    public void openConfigMenu(Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, ChatColor.translateAlternateColorCodes('&', "&6&lAFK Configuration"));
        
        ItemStack shopToggle = createConfigItem(
            plugin.getShopManager().isShopEnabled() ? "LIME_DYE" : "GRAY_DYE",
            "&e&lShop System",
            Arrays.asList(
                "&7Status: " + (plugin.getShopManager().isShopEnabled() ? "&aEnabled" : "&cDisabled"),
                "",
                "&eClick to toggle!"
            )
        );
        inv.setItem(10, shopToggle);
        
        ItemStack vaultToggle = createConfigItem(
            plugin.getShopManager().isUseVaultEconomy() ? "EMERALD" : "GOLD_INGOT",
            "&e&lEconomy System",
            Arrays.asList(
                "&7Current: " + (plugin.getShopManager().isUseVaultEconomy() ? "&aVault" : "&6Internal"),
                "",
                "&eClick to toggle!"
            )
        );
        inv.setItem(11, vaultToggle);
        
        ItemStack editShop = createConfigItem(
            "CHEST",
            "&e&lEdit Shop",
            Arrays.asList(
                "&7Manage shop categories",
                "&7and items",
                "",
                "&eClick to open!"
            )
        );
        inv.setItem(12, editShop);
        
        ItemStack reload = createConfigItem(
            "COMMAND_BLOCK",
            "&e&lReload Config",
            Arrays.asList(
                "&7Reload all configuration",
                "&7files",
                "",
                "&eClick to reload!"
            )
        );
        inv.setItem(13, reload);
        
        currentMenu.put(player.getUniqueId(), "config_main");
        player.openInventory(inv);
    }
    
    public void openShopEditMenu(Player player) {
        Inventory inv = Bukkit.createInventory(null, 54, ChatColor.translateAlternateColorCodes('&', "&6&lEdit Shop"));
        
        int slot = 0;
        for (ShopCategory category : plugin.getShopManager().getCategories().values()) {
            ItemStack item = createCategoryEditItem(category);
            inv.setItem(slot++, item);
        }
        
        ItemStack backButton = XMaterial.matchXMaterial("ARROW").map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.ARROW));
        ItemMeta backMeta = backButton.getItemMeta();
        if (backMeta != null) {
            backMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&c&lBack"));
            backButton.setItemMeta(backMeta);
        }
        inv.setItem(49, backButton);
        
        currentMenu.put(player.getUniqueId(), "shop_edit");
        player.openInventory(inv);
    }
    
    private ItemStack createCategoryItem(ShopCategory category) {
        ItemStack item = XMaterial.matchXMaterial(category.getIcon()).map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.CHEST));
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', category.getName()));
            
            List<String> lore = new ArrayList<>();
            for (String line : category.getLore()) {
                lore.add(ChatColor.translateAlternateColorCodes('&', line));
            }
            meta.setLore(lore);
            
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    private ItemStack createCategoryEditItem(ShopCategory category) {
        ItemStack item = XMaterial.matchXMaterial(category.getIcon()).map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.CHEST));
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', category.getName()));
            
            List<String> lore = new ArrayList<>();
            lore.add(ChatColor.translateAlternateColorCodes('&', "&7Status: " + (category.isEnabled() ? "&aEnabled" : "&cDisabled")));
            lore.add(ChatColor.translateAlternateColorCodes('&', "&7Slot: &e" + category.getSlot()));
            lore.add("");
            lore.add(ChatColor.translateAlternateColorCodes('&', "&eLeft-click to toggle"));
            lore.add(ChatColor.translateAlternateColorCodes('&', "&eRight-click to edit items"));
            meta.setLore(lore);
            
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    private ItemStack createShopItem(ShopItem shopItem, Player player) {
        ItemStack item = XMaterial.matchXMaterial(shopItem.getMaterial()).map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.STONE));
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', shopItem.getName()));
            
            List<String> lore = new ArrayList<>();
            for (String line : shopItem.getLore()) {
                String processedLine = line.replace("{price}", plugin.getAfkEconomy().format(shopItem.getPrice()));
                processedLine = processedLine.replace("{stock}", shopItem.getStock() == -1 ? "Unlimited" : String.valueOf(shopItem.getStock()));
                lore.add(ChatColor.translateAlternateColorCodes('&', processedLine));
            }
            meta.setLore(lore);
            
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    private ItemStack createConfigItem(String material, String name, List<String> lore) {
        ItemStack item = XMaterial.matchXMaterial(material).map(XMaterial::parseItem).orElse(new ItemStack(org.bukkit.Material.STONE));
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
            
            List<String> coloredLore = new ArrayList<>();
            for (String line : lore) {
                coloredLore.add(ChatColor.translateAlternateColorCodes('&', line));
            }
            meta.setLore(coloredLore);
            
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    public String getCurrentCategory(Player player) {
        return currentCategory.get(player.getUniqueId());
    }
    
    public String getCurrentMenu(Player player) {
        return currentMenu.get(player.getUniqueId());
    }
    
    public void clearCategory(Player player) {
        currentCategory.remove(player.getUniqueId());
    }
    
    public void clearMenu(Player player) {
        currentMenu.remove(player.getUniqueId());
    }
}