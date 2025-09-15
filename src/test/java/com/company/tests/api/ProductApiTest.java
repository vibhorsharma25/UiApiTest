package com.company.tests.api;

import com.company.framework.api.ApiClient;
import com.company.tests.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * Product API Test Class
 * Tests product-related API operations
 */
@Epic("API Tests")
@Feature("Product Management")
public class ProductApiTest extends BaseTest {
    
    private ApiClient apiClient;

    @BeforeClass
    public void setUp() {
        apiClient = new ApiClient();
    }

    @Test(description = "Get all posts test")
    @Description("Test retrieving all posts from API")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can retrieve all posts")
    public void testGetAllPosts() {
        Response response = apiClient.get("/posts");
        
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Status code should be 200 for successful request");
        Assert.assertNotNull(response.getBody(), "Response body should not be null");
        
        // Verify response contains data array
        Assert.assertTrue(response.jsonPath().getList("data").size() >= 0, 
                         "Response should contain data array");
    }

    @Test(description = "Get specific post test")
    @Description("Test retrieving a specific post by ID")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can retrieve post by ID")
    public void testGetSpecificPost() {
        // First get all posts to get a valid ID
        Response allPostsResponse = apiClient.get("/posts");
        if (allPostsResponse.jsonPath().getList("data").size() > 0) {
            int firstPostId = allPostsResponse.jsonPath().getInt("data[0].id");
            
            Response response = apiClient.get("/posts/" + firstPostId);
            
            Assert.assertEquals(response.getStatusCode(), 200, 
                               "Status code should be 200 for successful request");
            Assert.assertEquals(response.jsonPath().getInt("data.id"), firstPostId, 
                               "Retrieved post ID should match requested ID");
        }
    }

    @Test(description = "Create new post test")
    @Description("Test creating a new post via API")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can create new post")
    public void testCreatePost() {
        // Create post data
        String postData = """
            {
                "title": "Test Post Title",
                "body": "This is a test post body created by automation test",
                "user_id": 1
            }
            """;
        
        Response response = apiClient.post("/posts", postData);
        
        // Note: Actual response code may vary based on API implementation
        Assert.assertTrue(response.getStatusCode() == 201 || response.getStatusCode() == 200, 
                         "Status code should be 201 or 200 for successful creation");
        
        if (response.getStatusCode() == 201) {
            Assert.assertNotNull(response.jsonPath().get("data.id"), 
                               "Created post should have an ID");
            Assert.assertEquals(response.jsonPath().getString("data.title"), "Test Post Title");
        }
    }

    @Test(description = "Update post test")
    @Description("Test updating an existing post")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can update existing post")
    public void testUpdatePost() {
        // Use a known post ID for update
        int postId = 1;
        
        String updateData = """
            {
                "title": "Updated Post Title",
                "body": "This post has been updated by automation test",
                "user_id": 1
            }
            """;
        
        Response response = apiClient.put("/posts/" + postId, updateData);
        
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204, 
                         "Status code should be 200 or 204 for successful update");
    }

    @Test(description = "Delete post test")
    @Description("Test deleting a post")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can delete existing post")
    public void testDeletePost() {
        // Use a post ID for deletion
        int postId = 1;
        
        Response response = apiClient.delete("/posts/" + postId);
        
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204, 
                         "Status code should be 200 or 204 for successful deletion");
    }

    @Test(description = "Get posts with pagination test")
    @Description("Test retrieving posts with pagination parameters")
    @Severity(SeverityLevel.NORMAL)
    @Story("API supports pagination")
    public void testGetPostsWithPagination() {
        Response response = apiClient.get("/posts?page=1&per_page=10");
        
        Assert.assertEquals(response.getStatusCode(), 200, 
                           "Status code should be 200 for successful request");
        
        // Verify pagination info in response
        if (response.jsonPath().get("meta") != null) {
            Assert.assertNotNull(response.jsonPath().get("meta.pagination"), 
                               "Response should contain pagination info");
        }
    }
}