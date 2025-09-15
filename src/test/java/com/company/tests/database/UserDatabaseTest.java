package com.company.tests.database;

import com.company.framework.database.UserRepository;
import com.company.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

/**
 * Database Test Class
 * Tests database operations and data validation
 */
@Epic("Database Tests")
@Feature("User Data Management")
public class UserDatabaseTest extends BaseTest {
    
    private UserRepository userRepository;

    @BeforeClass
    public void setUp() {
        userRepository = new UserRepository();
    }

    @Test(description = "Get all users from database test")
    @Description("Test retrieving all users from database")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can retrieve all users from database")
    public void testGetAllUsers() {
        List<Map<String, Object>> users = userRepository.getAllUsers();
        
        Assert.assertNotNull(users, "Users list should not be null");
        Assert.assertTrue(users.size() > 0, "Database should contain test users");
        
        // Verify first user has required fields
        Map<String, Object> firstUser = users.get(0);
        Assert.assertNotNull(firstUser.get("id"), "User should have ID");
        Assert.assertNotNull(firstUser.get("name"), "User should have name");
        Assert.assertNotNull(firstUser.get("email"), "User should have email");
        Assert.assertNotNull(firstUser.get("status"), "User should have status");
    }

    @Test(description = "Get user by ID test")
    @Description("Test retrieving specific user by ID")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can retrieve user by ID")
    public void testGetUserById() {
        // Get first user ID
        List<Map<String, Object>> users = userRepository.getAllUsers();
        if (!users.isEmpty()) {
            int userId = (Integer) users.get(0).get("id");
            
            Map<String, Object> user = userRepository.getUserById(userId);
            
            Assert.assertNotNull(user, "User should be found");
            Assert.assertEquals(user.get("id"), userId, "Retrieved user ID should match");
        }
    }

    @Test(description = "Get users by status test")
    @Description("Test retrieving users filtered by status")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can filter users by status")
    public void testGetUsersByStatus() {
        List<Map<String, Object>> activeUsers = userRepository.getUsersByStatus("active");
        
        Assert.assertNotNull(activeUsers, "Active users list should not be null");
        
        // Verify all returned users have active status
        for (Map<String, Object> user : activeUsers) {
            Assert.assertEquals(user.get("status"), "active", 
                              "All returned users should have active status");
        }
    }

    @Test(description = "Get user count test")
    @Description("Test getting total user count")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can count total users")
    public void testGetUserCount() {
        int totalUsers = userRepository.getUserCount();
        int activeUsers = userRepository.getActiveUserCount();
        
        Assert.assertTrue(totalUsers > 0, "Total user count should be greater than 0");
        Assert.assertTrue(activeUsers >= 0, "Active user count should be >= 0");
        Assert.assertTrue(activeUsers <= totalUsers, 
                         "Active users should not exceed total users");
    }

    @Test(description = "User exists test")
    @Description("Test checking if user exists")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can verify user existence")
    public void testUserExists() {
        // Test with existing user
        List<Map<String, Object>> users = userRepository.getAllUsers();
        if (!users.isEmpty()) {
            int existingUserId = (Integer) users.get(0).get("id");
            Assert.assertTrue(userRepository.userExists(existingUserId), 
                            "Existing user should be found");
        }
        
        // Test with non-existing user
        Assert.assertFalse(userRepository.userExists(999999), 
                          "Non-existing user should not be found");
    }

    @Test(description = "Email exists test")
    @Description("Test checking if email exists")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can verify email existence")
    public void testEmailExists() {
        // Test with existing email
        List<Map<String, Object>> users = userRepository.getAllUsers();
        if (!users.isEmpty()) {
            String existingEmail = (String) users.get(0).get("email");
            Assert.assertTrue(userRepository.emailExists(existingEmail), 
                            "Existing email should be found");
        }
        
        // Test with non-existing email
        Assert.assertFalse(userRepository.emailExists("nonexistent@example.com"), 
                          "Non-existing email should not be found");
    }

    @Test(description = "Get user by email test")
    @Description("Test retrieving user by email address")
    @Severity(SeverityLevel.NORMAL)
    @Story("System can retrieve user by email")
    public void testGetUserByEmail() {
        // Get first user's email
        List<Map<String, Object>> users = userRepository.getAllUsers();
        if (!users.isEmpty()) {
            String userEmail = (String) users.get(0).get("email");
            
            Map<String, Object> user = userRepository.getUserByEmail(userEmail);
            
            Assert.assertNotNull(user, "User should be found by email");
            Assert.assertEquals(user.get("email"), userEmail, "Retrieved user email should match");
        }
    }

    @Test(description = "Database data integrity test")
    @Description("Test database data integrity and constraints")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Database maintains data integrity")
    public void testDataIntegrity() {
        List<Map<String, Object>> users = userRepository.getAllUsers();
        
        for (Map<String, Object> user : users) {
            // Verify required fields are not null
            Assert.assertNotNull(user.get("id"), "User ID should not be null");
            Assert.assertNotNull(user.get("name"), "User name should not be null");
            Assert.assertNotNull(user.get("email"), "User email should not be null");
            Assert.assertNotNull(user.get("status"), "User status should not be null");
            
            // Verify data types
            Assert.assertTrue(user.get("id") instanceof Integer, "User ID should be integer");
            Assert.assertTrue(user.get("name") instanceof String, "User name should be string");
            Assert.assertTrue(user.get("email") instanceof String, "User email should be string");
            Assert.assertTrue(user.get("status") instanceof String, "User status should be string");
            
            // Verify email format (basic check)
            String email = (String) user.get("email");
            Assert.assertTrue(email.contains("@"), "Email should contain @ symbol");
            Assert.assertTrue(email.contains("."), "Email should contain domain extension");
        }
    }
}