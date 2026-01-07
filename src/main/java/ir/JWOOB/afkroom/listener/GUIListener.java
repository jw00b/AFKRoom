package ir.JWOOB.afkroom.listener;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import ir.JWOOB.afkroom.shop.ShopCategory;
import ir.JWOOB.afkroom.shop.ShopItem;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class GUIListener implements Listener {
    private final AFKRoomPlugin plugin;
    
    public GUIListener(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        
        Player player = (Player) event.getWhoClicked();
        String currentMenu = plugin.getGuiManager().getCurrentMenu(player);
        
        if (currentMenu == null) {
            return;
        }
        
        event.setCancelled(true);
        
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) {
            return;
        }
        
        int slot = event.getSlot();
        
        if (currentMenu.equals("shop_main")) {
            handleShopMainClick(player, slot);
        } else if (currentMenu.equals("shop_category")) {
            handleShopCategoryClick(player, slot);
        } else if (currentMenu.equals("config_main")) {
            handleConfigMainClick(player, slot);
        } else if (currentMenu.equals("shop_edit")) {
            handleShopEditClick(player, slot, event.isLeftClick());
        }
    }
    
    private void handleShopMainClick(Player player, int slot) {
        for (ShopCategory category : plugin.getShopManager().getCategories().values()) {
            if (category.getSlot() == slot && category.isEnabled()) {
                plugin.getGuiManager().openCategoryMenu(player, category.getId());
                return;
            }
        }
    }
    
    private void handleShopCategoryClick(Player player, int slot) {
        if (slot == 49) {
            plugin.getGuiManager().openShopMenu(player);
            return;
        }
        
        String currentCategory = plugin.getGuiManager().getCurrentCategory(player);
        if (currentCategory != null) {
            for (ShopItem item : plugin.getShopManager().getItemsByCategory(currentCategory)) {
                if (item.getSlot() == slot && item.isEnabled()) {
                    handlePurchase(player, item);
                    return;
                }
            }
        }
    }
    
    private void handleConfigMainClick(Player player, int slot) {
        switch (slot) {
            case 10:
                plugin.getShopManager().toggleShop(!plugin.getShopManager().isShopEnabled());
                player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("config.shop-toggled"));
                plugin.getGuiManager().openConfigMenu(player);
                break;
            case 11:
                plugin.getShopManager().toggleVaultEconomy(!plugin.getShopManager().isUseVaultEconomy());
                player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("config.vault-toggled"));
                plugin.getGuiManager().openConfigMenu(player);
                break;
            case 12:
                plugin.getGuiManager().openShopEditMenu(player);
                break;
            case 13:
                plugin.reload();
                player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("admin.reload"));
                player.closeInventory();
                break;
        }
    }
    
    private void handleShopEditClick(Player player, int slot, boolean leftClick) {
        if (slot == 49) {
            plugin.getGuiManager().openConfigMenu(player);
            return;
        }
        
        int index = 0;
        for (ShopCategory category : plugin.getShopManager().getCategories().values()) {
            if (index == slot) {
                if (leftClick) {
                    category.setEnabled(!category.isEnabled());
                    plugin.getShopManager().saveCategory(category);
                    player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("config.category-toggled"));
                    plugin.getGuiManager().openShopEditMenu(player);
                } else {
                    player.sendMessage(ChatColor.YELLOW + "Edit items feature coming soon!");
                }
                return;
            }
            index++;
        }
    }
    
    private void handlePurchase(Player player, ShopItem item) {
        plugin.getAfkEconomy().has(player.getUniqueId(), item.getPrice()).thenAccept(hasEnough -> {
            if (!hasEnough) {
                Map<String, String> placeholders = new HashMap<>();
                placeholders.put("required", plugin.getAfkEconomy().format(item.getPrice()));
                player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("shop.insufficient-funds", placeholders));
                return;
            }
            
            plugin.getAfkEconomy().withdraw(player.getUniqueId(), item.getPrice()).thenAccept(success -> {
                if (success) {
                    Map<String, String> placeholders = new HashMap<>();
                    placeholders.put("item", item.getName());
                    player.sendMessage(plugin.getLanguageManager().getMessageWithPrefix("shop.purchase-success", placeholders));
                    player.closeInventory();
                }
            });
        });
    }
}