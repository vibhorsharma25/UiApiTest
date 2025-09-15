package com.company.tests.ui;

import com.company.framework.pages.LoginPage;
import com.company.framework.pages.ProductsPage;
import com.company.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login Test Class
 * Tests login functionality on SauceDemo website
 */
@Epic("UI Tests")
@Feature("Authentication")
public class LoginTest extends BaseTest {

    @Test(description = "Valid user login test")
    @Description("Test login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage();
        
        ProductsPage productsPage = loginPage
                .navigateToLoginPage()
                .login("standard_user", "secret_sauce");
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
                         "Products page should be displayed after successful login");
        Assert.assertTrue(productsPage.getProductCount() > 0, 
                         "Products should be visible on the page");
    }

    @Test(description = "Invalid user login test")
    @Description("Test login with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    @Story("User cannot login with invalid credentials")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage();
        
        loginPage.navigateToLoginPage()
                .login("invalid_user", "wrong_password");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username and password do not match"), 
                         "Error message should be displayed for invalid login");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
                         "User should remain on login page after failed login");
    }

    @Test(description = "Empty credentials login test")
    @Description("Test login with empty username and password")
    @Severity(SeverityLevel.NORMAL)
    @Story("User cannot login with empty credentials")
    public void testEmptyCredentialsLogin() {
        LoginPage loginPage = new LoginPage();
        
        loginPage.navigateToLoginPage()
                .login("", "");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username is required"), 
                         "Error message should be displayed for empty credentials");
    }

    @Test(description = "Locked user login test")
    @Description("Test login with locked user account")
    @Severity(SeverityLevel.NORMAL)
    @Story("Locked user cannot login")
    public void testLockedUserLogin() {
        LoginPage loginPage = new LoginPage();
        
        loginPage.navigateToLoginPage()
                .login("locked_out_user", "secret_sauce");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("locked out"), 
                         "Error message should be displayed for locked user");
    }
}