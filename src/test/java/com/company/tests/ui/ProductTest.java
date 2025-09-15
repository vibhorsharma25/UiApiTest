package com.company.tests.ui;

import com.company.framework.pages.LoginPage;
import com.company.framework.pages.ProductsPage;
import com.company.framework.pages.CartPage;
import com.company.framework.pages.CheckoutPage;
import com.company.framework.pages.CheckoutOverviewPage;
import com.company.framework.pages.CheckoutCompletePage;
import com.company.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Product Test Class
 * Tests product-related functionality
 */
@Epic("UI Tests")
@Feature("E-commerce")
public class ProductTest extends BaseTest {
    
    private ProductsPage productsPage;

    @BeforeMethod
    public void loginUser() {
        LoginPage loginPage = new LoginPage();
        productsPage = loginPage
                .navigateToLoginPage()
                .login("standard_user", "secret_sauce");
    }

    @Test(description = "Add product to cart test")
    @Description("Test adding a product to shopping cart")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can add products to cart")
    public void testAddProductToCart() {
        productsPage.addFirstProductToCart();
        
        String cartBadgeCount = productsPage.getCartBadgeCount();
        Assert.assertEquals(cartBadgeCount, "1", 
                           "Cart badge should show 1 item after adding product");
    }

    @Test(description = "View cart test")
    @Description("Test viewing shopping cart contents")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can view cart contents")
    public void testViewCart() {
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.clickShoppingCart();
        
        Assert.assertTrue(cartPage.isCartPageDisplayed(), 
                         "Cart page should be displayed");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, 
                           "Cart should contain 1 item");
    }

    @Test(description = "Complete purchase test")
    @Description("Test complete purchase flow")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can complete purchase")
    public void testCompletePurchase() {
        // Add product and go to cart
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.clickShoppingCart();
        
        // Proceed to checkout
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), 
                         "Checkout page should be displayed");
        
        // Fill checkout information
        CheckoutOverviewPage overviewPage = checkoutPage
                .fillCheckoutInformation("John", "Doe", "12345")
                .continueToOverview();
        
        Assert.assertTrue(overviewPage.isCheckoutOverviewPageDisplayed(), 
                         "Checkout overview page should be displayed");
        
        // Complete order
        CheckoutCompletePage completePage = overviewPage.finishOrder();
        Assert.assertTrue(completePage.isOrderComplete(), 
                         "Order should be completed successfully");
        Assert.assertTrue(completePage.getCompletionMessage().contains("dispatched"), 
                         "Completion message should confirm order dispatch");
    }

    @Test(description = "Continue shopping from cart test")
    @Description("Test continuing shopping from cart page")
    @Severity(SeverityLevel.NORMAL)
    @Story("User can continue shopping from cart")
    public void testContinueShoppingFromCart() {
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.clickShoppingCart();
        
        ProductsPage returnedProductsPage = cartPage.continueShopping();
        Assert.assertTrue(returnedProductsPage.isProductsPageDisplayed(), 
                         "Should return to products page when continuing shopping");
    }
}