package com.company.framework.database;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

/**
 * User Repository implementing Repository pattern
 */
public class UserRepository {
    private static final Logger logger = LoggerFactory.getLogger(UserRepository.class);
    private final DatabaseManager databaseManager;

    public UserRepository() {
        this.databaseManager = DatabaseManager.getInstance();
    }

    public List<Map<String, Object>> getAllUsers() {
        String sql = "SELECT * FROM users ORDER BY id";
        return databaseManager.executeQuery(sql);
    }

    public Map<String, Object> getUserById(int userId) {
        String sql = "SELECT * FROM users WHERE id = ?";
        List<Map<String, Object>> results = databaseManager.executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Map<String, Object>> getUsersByStatus(String status) {
        String sql = "SELECT * FROM users WHERE status = ? ORDER BY id";
        return databaseManager.executeQuery(sql, status);
    }

    public Map<String, Object> getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        List<Map<String, Object>> results = databaseManager.executeQuery(sql, email);
        return results.isEmpty() ? null : results.get(0);
    }

    public int getUserCount() {
        String sql = "SELECT COUNT(*) as count FROM users";
        List<Map<String, Object>> results = databaseManager.executeQuery(sql);
        return results.isEmpty() ? 0 : ((Number) results.get(0).get("count")).intValue();
    }

    public int getActiveUserCount() {
        String sql = "SELECT COUNT(*) as count FROM users WHERE status = 'active'";
        List<Map<String, Object>> results = databaseManager.executeQuery(sql);
        return results.isEmpty() ? 0 : ((Number) results.get(0).get("count")).intValue();
    }

    public int createUser(String name, String email, String status) {
        String sql = "INSERT INTO users (name, email, status) VALUES (?, ?, ?)";
        return databaseManager.executeUpdate(sql, name, email, status);
    }

    public int updateUser(int userId, String name, String email, String status) {
        String sql = "UPDATE users SET name = ?, email = ?, status = ? WHERE id = ?";
        return databaseManager.executeUpdate(sql, name, email, status, userId);
    }

    public int deleteUser(int userId) {
        String sql = "DELETE FROM users WHERE id = ?";
        return databaseManager.executeUpdate(sql, userId);
    }

    public boolean userExists(int userId) {
        return getUserById(userId) != null;
    }

    public boolean emailExists(String email) {
        return getUserByEmail(email) != null;
    }
}