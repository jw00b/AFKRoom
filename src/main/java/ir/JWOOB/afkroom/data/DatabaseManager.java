package ir.JWOOB.afkroom.data;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import ir.JWOOB.afkroom.AFKRoomPlugin;
import lombok.Getter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Getter
public class DatabaseManager {
    private final AFKRoomPlugin plugin;
    private HikariDataSource dataSource;
    private String databaseType;
    
    public DatabaseManager(AFKRoomPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void initialize() {
        this.databaseType = plugin.getConfigManager().getDatabaseType();
        
        if (databaseType.equals("MYSQL")) {
            setupMySQL();
        } else {
            setupSQLite();
        }
        
        createTables();
    }
    
    private void setupMySQL() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://" + plugin.getConfigManager().getMySQLHost() + ":" + 
                         plugin.getConfigManager().getMySQLPort() + "/" + 
                         plugin.getConfigManager().getMySQLDatabase());
        config.setUsername(plugin.getConfigManager().getMySQLUsername());
        config.setPassword(plugin.getConfigManager().getMySQLPassword());
        config.setMaximumPoolSize(plugin.getConfigManager().getMySQLPoolSize());
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        
        this.dataSource = new HikariDataSource(config);
    }
    
    private void setupSQLite() {
        HikariConfig config = new HikariConfig();
        String path = plugin.getDataFolder().getAbsolutePath() + "/" + plugin.getConfigManager().getSQLiteFile();
        config.setJdbcUrl("jdbc:sqlite:" + path);
        config.setMaximumPoolSize(1);
        
        this.dataSource = new HikariDataSource(config);
    }
    
    private void createTables() {
        try (Connection conn = getConnection()) {
            String playerData = "CREATE TABLE IF NOT EXISTS afk_players (" +
                "uuid VARCHAR(36) PRIMARY KEY," +
                "coins BIGINT DEFAULT 0," +
                "total_earned BIGINT DEFAULT 0," +
                "total_spent BIGINT DEFAULT 0," +
                "total_time_minutes BIGINT DEFAULT 0," +
                "current_rank INT DEFAULT 1," +
                "daily_streak INT DEFAULT 0," +
                "last_daily_claim BIGINT DEFAULT 0," +
                "last_update BIGINT DEFAULT 0" +
                ")";
            
            String boosters = "CREATE TABLE IF NOT EXISTS afk_boosters (" +
                "id INTEGER PRIMARY KEY " + (databaseType.equals("MYSQL") ? "AUTO_INCREMENT" : "AUTOINCREMENT") + "," +
                "uuid VARCHAR(36) NOT NULL," +
                "type VARCHAR(50) NOT NULL," +
                "multiplier DOUBLE NOT NULL," +
                "expires_at BIGINT NOT NULL" +
                ")";
            
            String quests = "CREATE TABLE IF NOT EXISTS afk_quests (" +
                "uuid VARCHAR(36) NOT NULL," +
                "quest_id VARCHAR(50) NOT NULL," +
                "progress INT DEFAULT 0," +
                "completed BOOLEAN DEFAULT FALSE," +
                "claimed BOOLEAN DEFAULT FALSE," +
                "reset_date VARCHAR(20) NOT NULL," +
                "PRIMARY KEY (uuid, quest_id, reset_date)" +
                ")";
            
            String achievements = "CREATE TABLE IF NOT EXISTS afk_achievements (" +
                "uuid VARCHAR(36) NOT NULL," +
                "achievement_id VARCHAR(50) NOT NULL," +
                "unlocked_at BIGINT NOT NULL," +
                "PRIMARY KEY (uuid, achievement_id)" +
                ")";
            
            String purchases = "CREATE TABLE IF NOT EXISTS afk_purchases (" +
                "id INTEGER PRIMARY KEY " + (databaseType.equals("MYSQL") ? "AUTO_INCREMENT" : "AUTOINCREMENT") + "," +
                "uuid VARCHAR(36) NOT NULL," +
                "item_id VARCHAR(50) NOT NULL," +
                "price INT NOT NULL," +
                "purchased_at BIGINT NOT NULL" +
                ")";
            
            String cooldowns = "CREATE TABLE IF NOT EXISTS afk_cooldowns (" +
                "uuid VARCHAR(36) NOT NULL," +
                "item_id VARCHAR(50) NOT NULL," +
                "expires_at BIGINT NOT NULL," +
                "PRIMARY KEY (uuid, item_id)" +
                ")";
            
            try (PreparedStatement stmt = conn.prepareStatement(playerData)) {
                stmt.execute();
            }
            try (PreparedStatement stmt = conn.prepareStatement(boosters)) {
                stmt.execute();
            }
            try (PreparedStatement stmt = conn.prepareStatement(quests)) {
                stmt.execute();
            }
            try (PreparedStatement stmt = conn.prepareStatement(achievements)) {
                stmt.execute();
            }
            try (PreparedStatement stmt = conn.prepareStatement(purchases)) {
                stmt.execute();
            }
            try (PreparedStatement stmt = conn.prepareStatement(cooldowns)) {
                stmt.execute();
            }
            
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to create tables: " + e.getMessage());
        }
    }
    
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
    
    public CompletableFuture<Long> getCoins(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement("SELECT coins FROM afk_players WHERE uuid = ?")) {
                stmt.setString(1, uuid.toString());
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    return rs.getLong("coins");
                }
                return 0L;
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to get coins: " + e.getMessage());
                return 0L;
            }
        });
    }
    
    public CompletableFuture<Void> setCoins(UUID uuid, long amount) {
        return CompletableFuture.runAsync(() -> {
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO afk_players (uuid, coins, last_update) VALUES (?, ?, ?) " +
                     "ON " + (databaseType.equals("MYSQL") ? "DUPLICATE KEY" : "CONFLICT(uuid)") + 
                     " UPDATE SET coins = ?, last_update = ?")) {
                
                long now = System.currentTimeMillis();
                stmt.setString(1, uuid.toString());
                stmt.setLong(2, amount);
                stmt.setLong(3, now);
                stmt.setLong(4, amount);
                stmt.setLong(5, now);
                stmt.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to set coins: " + e.getMessage());
            }
        });
    }
    
    public CompletableFuture<Void> addCoins(UUID uuid, long amount) {
        return getCoins(uuid).thenCompose(current -> setCoins(uuid, current + amount));
    }
    
    public CompletableFuture<Boolean> removeCoins(UUID uuid, long amount) {
        return getCoins(uuid).thenCompose(current -> {
            if (current >= amount) {
                return setCoins(uuid, current - amount).thenApply(v -> true);
            }
            return CompletableFuture.completedFuture(false);
        });
    }
    
    public void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}