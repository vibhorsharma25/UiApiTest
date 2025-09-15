package com.company.framework.api;

import com.company.framework.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * API Client using Repository pattern
 * Encapsulates REST API operations
 */
public class ApiClient {
    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);
    private final String baseUrl;

    public ApiClient() {
        this.baseUrl = ConfigManager.getInstance().getApiBaseUrl();
        RestAssured.baseURI = baseUrl;
    }

    private RequestSpecification getBaseRequest() {
        return RestAssured.given()
                .contentType("application/json")
                .accept("application/json");
    }

    public Response get(String endpoint) {
        logger.info("GET request to: {}{}", baseUrl, endpoint);
        Response response = getBaseRequest().get(endpoint);
        logResponse(response);
        return response;
    }

    public Response post(String endpoint, Object body) {
        logger.info("POST request to: {}{}", baseUrl, endpoint);
        Response response = getBaseRequest()
                .body(body)
                .post(endpoint);
        logResponse(response);
        return response;
    }

    public Response put(String endpoint, Object body) {
        logger.info("PUT request to: {}{}", baseUrl, endpoint);
        Response response = getBaseRequest()
                .body(body)
                .put(endpoint);
        logResponse(response);
        return response;
    }

    public Response delete(String endpoint) {
        logger.info("DELETE request to: {}{}", baseUrl, endpoint);
        Response response = getBaseRequest().delete(endpoint);
        logResponse(response);
        return response;
    }

    public Response get(String endpoint, Map<String, Object> queryParams) {
        logger.info("GET request to: {}{} with params: {}", baseUrl, endpoint, queryParams);
        Response response = getBaseRequest()
                .queryParams(queryParams)
                .get(endpoint);
        logResponse(response);
        return response;
    }

    public Response postWithHeaders(String endpoint, Object body, Map<String, String> headers) {
        logger.info("POST request to: {}{} with headers: {}", baseUrl, endpoint, headers);
        RequestSpecification request = getBaseRequest();
        headers.forEach(request::header);
        Response response = request.body(body).post(endpoint);
        logResponse(response);
        return response;
    }

    private void logResponse(Response response) {
        logger.info("Response status: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.getBody().asString());
    }
}