package com.company.framework.api.services;

import com.company.framework.api.ApiClient;
import com.company.framework.api.models.User;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * User Service Layer
 * Business logic for User API operations
 */
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final ApiClient apiClient;
    private final String USERS_ENDPOINT = "/users";

    public UserService() {
        this.apiClient = new ApiClient();
    }

    public Response getAllUsers() {
        logger.info("Getting all users");
        return apiClient.get(USERS_ENDPOINT);
    }

    public Response getUserById(int userId) {
        logger.info("Getting user by ID: {}", userId);
        return apiClient.get(USERS_ENDPOINT + "/" + userId);
    }

    public Response createUser(User user) {
        logger.info("Creating new user: {}", user.getName());
        return apiClient.post(USERS_ENDPOINT, user);
    }

    public Response updateUser(int userId, User user) {
        logger.info("Updating user ID: {}", userId);
        return apiClient.put(USERS_ENDPOINT + "/" + userId, user);
    }

    public Response deleteUser(int userId) {
        logger.info("Deleting user ID: {}", userId);
        return apiClient.delete(USERS_ENDPOINT + "/" + userId);
    }

    public User createUserObject(String name, String email, String gender, String status) {
        return new User(name, email, gender, status);
    }

    public boolean isValidUser(User user) {
        return user.getName() != null && !user.getName().isEmpty() &&
               user.getEmail() != null && !user.getEmail().isEmpty() &&
               user.getGender() != null && !user.getGender().isEmpty() &&
               user.getStatus() != null && !user.getStatus().isEmpty();
    }
}