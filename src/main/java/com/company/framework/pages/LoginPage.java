package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

/**
 * Login Page Object following POM pattern
 */
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @Step("Navigate to login page")
    public LoginPage navigateToLoginPage() {
        String loginUrl = configManager.getBaseUrl();
        driver.get(loginUrl);
        logger.info("Navigated to login page: {}", loginUrl);
        return this;
    }

    @Step("Login with username: {username}")
    public ProductsPage login(String username, String password) {
        enterText(usernameField, username);
        enterText(passwordField, password);
        clickElement(loginButton);
        logger.info("Attempted login with username: {}", username);
        return new ProductsPage();
    }

    @Step("Get error message")
    public String getErrorMessage() {
        if (isElementDisplayed(errorMessage)) {
            return getElementText(errorMessage);
        }
        return "";
    }

    @Step("Verify login page is displayed")
    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(loginButton) && 
               isElementDisplayed(usernameField) && 
               isElementDisplayed(passwordField);
    }
}