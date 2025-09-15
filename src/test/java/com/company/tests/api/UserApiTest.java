package com.company.tests.api;

import com.company.framework.api.models.User;
import com.company.framework.api.services.UserService;
import com.company.tests.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * User API Test Class
 * Tests CRUD operations for User API
 */
@Epic("API Tests")
@Feature("User Management")
public class UserApiTest extends BaseTest {
    
    private UserService userService;
    private int createdUserId;

    @BeforeClass
    public void setUp() {
        userService = new UserService();
    }

    @Test(description = "Get all users test", priority = 1)
    @Description("Test retrieving all users from API")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can retrieve all users")
    public void testGetAllUsers() {
        Response response = userService.getAllUsers();
        
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Status code should be 200 for successful request");
        Assert.assertNotNull(response.getBody(), "Response body should not be null");
        
        // Verify response contains data array
        Assert.assertTrue(response.jsonPath().get("data") != null, 
                         "Response should contain data array");
    }

    @Test(description = "Create new user test", priority = 2)
    @Description("Test creating a new user via API")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can create new user")
    public void testCreateUser() {
        String uniqueEmail = "test.user." + System.currentTimeMillis() + "@example.com";
        User newUser = userService.createUserObject(
                "Test User", 
                uniqueEmail, 
                "male", 
                "active"
        );
        
        Response response = userService.createUser(newUser);
        
        Assert.assertEquals(response.getStatusCode(), 201, 
                           "Status code should be 201 for successful creation");
        
        // Extract created user ID for subsequent tests
        createdUserId = response.jsonPath().getInt("data.id");
        Assert.assertTrue(createdUserId > 0, "Created user should have valid ID");
        
        // Verify user data
        Assert.assertEquals(response.jsonPath().getString("data.name"), newUser.getName());
        Assert.assertEquals(response.jsonPath().getString("data.email"), newUser.getEmail());
        Assert.assertEquals(response.jsonPath().getString("data.gender"), newUser.getGender());
        Assert.assertEquals(response.jsonPath().getString("data.status"), newUser.getStatus());
    }

    @Test(description = "Get user by ID test", priority = 3, dependsOnMethods = "testCreateUser")
    @Description("Test retrieving a specific user by ID")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can retrieve user by ID")
    public void testGetUserById() {
        Response response = userService.getUserById(createdUserId);
        
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Status code should be 200 for successful request");
        Assert.assertEquals(response.jsonPath().getInt("data.id"), createdUserId, 
                           "Retrieved user ID should match requested ID");
    }

    @Test(description = "Update user test", priority = 4, dependsOnMethods = "testCreateUser")
    @Description("Test updating an existing user")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can update existing user")
    public void testUpdateUser() {
        User updatedUser = userService.createUserObject(
                "Updated Test User", 
                "updated.test.user." + System.currentTimeMillis() + "@example.com", 
                "female", 
                "inactive"
        );
        
        Response response = userService.updateUser(createdUserId, updatedUser);
        
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Status code should be 200 for successful update");
        
        // Verify updated data
        Assert.assertEquals(response.jsonPath().getString("data.name"), updatedUser.getName());
        Assert.assertEquals(response.jsonPath().getString("data.email"), updatedUser.getEmail());
        Assert.assertEquals(response.jsonPath().getString("data.gender"), updatedUser.getGender());
        Assert.assertEquals(response.jsonPath().getString("data.status"), updatedUser.getStatus());
    }

    @Test(description = "Delete user test", priority = 5, dependsOnMethods = "testCreateUser")
    @Description("Test deleting a user")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can delete existing user")
    public void testDeleteUser() {
        Response response = userService.deleteUser(createdUserId);
        
        Assert.assertEquals(response.getStatusCode(), 204, 
                           "Status code should be 204 for successful deletion");
        
        // Verify user is deleted by trying to retrieve it
        Response getResponse = userService.getUserById(createdUserId);
        Assert.assertEquals(getResponse.getStatusCode(), 404, 
                           "Status code should be 404 for deleted user");
    }

    @Test(description = "Get non-existent user test")
    @Description("Test retrieving a non-existent user")
    @Severity(SeverityLevel.NORMAL)
    @Story("API handles non-existent user requests")
    public void testGetNonExistentUser() {
        int nonExistentId = 999999;
        Response response = userService.getUserById(nonExistentId);
        
        Assert.assertEquals(response.getStatusCode(), 404, 
                           "Status code should be 404 for non-existent user");
    }

    @Test(description = "Create user with invalid data test")
    @Description("Test creating user with invalid/missing data")
    @Severity(SeverityLevel.NORMAL)
    @Story("API validates user data")
    public void testCreateUserWithInvalidData() {
        User invalidUser = userService.createUserObject(
                "", // Empty name
                "invalid-email", // Invalid email format
                "unknown", // Invalid gender
                ""  // Empty status
        );
        
        Response response = userService.createUser(invalidUser);
        
        // API should return validation error
        Assert.assertTrue(response.getStatusCode() >= 400 && response.getStatusCode() < 500, 
                         "Status code should be 4xx for invalid data");
    }
}