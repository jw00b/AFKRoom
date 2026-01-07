package ir.JWOOB.afkroom.economy;

import ir.JWOOB.afkroom.AFKRoomPlugin;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class AFKEconomy {
    private final AFKRoomPlugin plugin;
    private final VaultEconomyProvider vaultProvider;
    
    public AFKEconomy(AFKRoomPlugin plugin) {
        this.plugin = plugin;
        this.vaultProvider = new VaultEconomyProvider(plugin);
    }
    
    public boolean isUsingVault() {
        return plugin.getShopManager().isUseVaultEconomy() && vaultProvider.isEnabled();
    }
    
    public CompletableFuture<Long> getBalance(UUID uuid) {
        if (isUsingVault()) {
            return vaultProvider.getBalance(uuid).thenApply(Double::longValue);
        }
        return plugin.getDatabaseManager().getCoins(uuid);
    }
    
    public CompletableFuture<Long> getBalance(Player player) {
        return getBalance(player.getUniqueId());
    }
    
    public CompletableFuture<Void> setBalance(UUID uuid, long amount) {
        if (isUsingVault()) {
            return vaultProvider.getBalance(uuid).thenCompose(current -> {
                double diff = amount - current;
                if (diff > 0) {
                    return vaultProvider.deposit(uuid, diff);
                } else if (diff < 0) {
                    return vaultProvider.withdraw(uuid, Math.abs(diff)).thenApply(v -> null);
                }
                return CompletableFuture.completedFuture(null);
            });
        }
        return plugin.getDatabaseManager().setCoins(uuid, Math.max(0, amount));
    }
    
    public CompletableFuture<Void> deposit(UUID uuid, long amount) {
        if (amount <= 0) return CompletableFuture.completedFuture(null);
        
        if (isUsingVault()) {
            return vaultProvider.deposit(uuid, amount);
        }
        return plugin.getDatabaseManager().addCoins(uuid, amount);
    }
    
    public CompletableFuture<Boolean> withdraw(UUID uuid, long amount) {
        if (amount <= 0) return CompletableFuture.completedFuture(false);
        
        if (isUsingVault()) {
            return vaultProvider.withdraw(uuid, amount);
        }
        return plugin.getDatabaseManager().removeCoins(uuid, amount);
    }
    
    public CompletableFuture<Boolean> has(UUID uuid, long amount) {
        if (isUsingVault()) {
            return vaultProvider.has(uuid, amount);
        }
        return getBalance(uuid).thenApply(balance -> balance >= amount);
    }
    
    public String format(long amount) {
        if (isUsingVault() && vaultProvider.isEnabled()) {
            return vaultProvider.format(amount);
        }
        return String.format("%,d", amount);
    }
}