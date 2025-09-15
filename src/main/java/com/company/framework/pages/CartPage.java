package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

import java.util.List;

/**
 * Shopping Cart Page Object
 */
public class CartPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @Step("Verify cart page is displayed")
    public boolean isCartPageDisplayed() {
        return isElementDisplayed(pageTitle) && 
               getElementText(pageTitle).equals("Your Cart");
    }

    @Step("Get number of items in cart")
    public int getCartItemCount() {
        return cartItems.size();
    }

    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        clickElement(continueShoppingButton);
        return new ProductsPage();
    }

    @Step("Proceed to checkout")
    public CheckoutPage proceedToCheckout() {
        clickElement(checkoutButton);
        return new CheckoutPage();
    }
}