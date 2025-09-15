package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

import java.util.List;

/**
 * Products Page Object
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(id = "shopping_cart_container")
    private WebElement shoppingCart;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(css = ".btn_primary.btn_small.btn_inventory")
    private List<WebElement> addToCartButtons;

    @Step("Verify products page is displayed")
    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(pageTitle) && 
               getElementText(pageTitle).equals("Products");
    }

    @Step("Get number of products displayed")
    public int getProductCount() {
        return productItems.size();
    }

    @Step("Add first product to cart")
    public ProductsPage addFirstProductToCart() {
        if (!addToCartButtons.isEmpty()) {
            clickElement(addToCartButtons.get(0));
            logger.info("Added first product to cart");
        }
        return this;
    }

    @Step("Get cart badge count")
    public String getCartBadgeCount() {
        if (isElementDisplayed(cartBadge)) {
            return getElementText(cartBadge);
        }
        return "0";
    }

    @Step("Click shopping cart")
    public CartPage clickShoppingCart() {
        clickElement(shoppingCart);
        return new CartPage();
    }
}