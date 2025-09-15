package com.company.framework.database;

import com.company.framework.config.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database Manager using HikariCP connection pooling
 * Implements Singleton pattern
 */
public class DatabaseManager {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseManager.class);
    private static DatabaseManager instance;
    private DataSource dataSource;
    private ConfigManager configManager;

    private DatabaseManager() {
        this.configManager = ConfigManager.getInstance();
        initializeDataSource();
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private void initializeDataSource() {
        HikariConfig config = new HikariConfig();
        
        // Using H2 in-memory database for demo purposes
        config.setJdbcUrl(configManager.getProperty("db.url", "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1"));
        config.setUsername(configManager.getProperty("db.username", "sa"));
        config.setPassword(configManager.getProperty("db.password", ""));
        config.setDriverClassName(configManager.getProperty("db.driver", "org.h2.Driver"));
        
        // Connection pool settings
        config.setMaximumPoolSize(configManager.getIntProperty("db.pool.max.size", 10));
        config.setMinimumIdle(configManager.getIntProperty("db.pool.min.idle", 5));
        config.setConnectionTimeout(configManager.getIntProperty("db.connection.timeout", 30000));
        config.setIdleTimeout(configManager.getIntProperty("db.idle.timeout", 600000));
        config.setMaxLifetime(configManager.getIntProperty("db.max.lifetime", 1800000));
        
        config.setConnectionTestQuery("SELECT 1");
        
        this.dataSource = new HikariDataSource(config);
        
        // Initialize test data
        initializeTestData();
        
        logger.info("Database connection pool initialized");
    }

    private void initializeTestData() {
        try (Connection connection = getConnection()) {
            // Create users table
            String createTableSql = """
                CREATE TABLE IF NOT EXISTS users (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    email VARCHAR(255) UNIQUE NOT NULL,
                    status VARCHAR(50) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;
            executeUpdate(createTableSql);
            
            // Insert test data
            String insertUserSql = """
                MERGE INTO users (name, email, status) VALUES (?, ?, ?)
                """;
            
            try (PreparedStatement statement = connection.prepareStatement(insertUserSql)) {
                // Insert test users
                String[][] testUsers = {
                    {"John Doe", "john.doe@example.com", "active"},
                    {"Jane Smith", "jane.smith@example.com", "active"},
                    {"Bob Wilson", "bob.wilson@example.com", "inactive"},
                    {"Alice Brown", "alice.brown@example.com", "active"}
                };
                
                for (String[] user : testUsers) {
                    statement.setString(1, user[0]);
                    statement.setString(2, user[1]);
                    statement.setString(3, user[2]);
                    statement.executeUpdate();
                }
            }
            
            logger.info("Test data initialized");
        } catch (SQLException e) {
            logger.error("Error initializing test data", e);
        }
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public List<Map<String, Object>> executeQuery(String sql, Object... parameters) {
        List<Map<String, Object>> results = new ArrayList<>();
        
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            // Set parameters
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            
            try (ResultSet resultSet = statement.executeQuery()) {
                int columnCount = resultSet.getMetaData().getColumnCount();
                
                while (resultSet.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = resultSet.getMetaData().getColumnName(i);
                        Object value = resultSet.getObject(i);
                        row.put(columnName.toLowerCase(), value);
                    }
                    results.add(row);
                }
            }
            
            logger.debug("Executed query: {} with {} results", sql, results.size());
        } catch (SQLException e) {
            logger.error("Error executing query: " + sql, e);
            throw new RuntimeException("Database query failed", e);
        }
        
        return results;
    }

    public int executeUpdate(String sql, Object... parameters) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            // Set parameters
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            
            int rowsAffected = statement.executeUpdate();
            logger.debug("Executed update: {} affected {} rows", sql, rowsAffected);
            return rowsAffected;
            
        } catch (SQLException e) {
            logger.error("Error executing update: " + sql, e);
            throw new RuntimeException("Database update failed", e);
        }
    }

    public void closeDataSource() {
        if (dataSource instanceof HikariDataSource) {
            ((HikariDataSource) dataSource).close();
            logger.info("Database connection pool closed");
        }
    }
}