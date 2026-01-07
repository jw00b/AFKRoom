package ir.JWOOB.afkroom.economy;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class VaultEconomyProvider {
    private final AFKRoomPlugin plugin;
    private Economy economy;
    private boolean enabled;
    
    public VaultEconomyProvider(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.enabled = false;
        setupEconomy();
    }
    
    private void setupEconomy() {
        if (Bukkit.getPluginManager().getPlugin("Vault") == null) {
            plugin.getLogger().warning("Vault not found! Using internal economy.");
            return;
        }
        
        RegisteredServiceProvider<Economy> rsp = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            plugin.getLogger().warning("No economy provider found! Using internal economy.");
            return;
        }
        
        economy = rsp.getProvider();
        enabled = true;
        plugin.getLogger().info("Vault economy hooked successfully: " + economy.getName());
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public CompletableFuture<Double> getBalance(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null) return 0.0;
            return economy.getBalance(player);
        });
    }
    
    public CompletableFuture<Void> deposit(UUID uuid, double amount) {
        return CompletableFuture.runAsync(() -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                economy.depositPlayer(player, amount);
            }
        });
    }
    
    public CompletableFuture<Boolean> withdraw(UUID uuid, double amount) {
        return CompletableFuture.supplyAsync(() -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null) return false;
            
            if (economy.has(player, amount)) {
                economy.withdrawPlayer(player, amount);
                return true;
            }
            return false;
        });
    }
    
    public CompletableFuture<Boolean> has(UUID uuid, double amount) {
        return CompletableFuture.supplyAsync(() -> {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null) return false;
            return economy.has(player, amount);
        });
    }
    
    public String format(double amount) {
        return economy.format(amount);
    }
}