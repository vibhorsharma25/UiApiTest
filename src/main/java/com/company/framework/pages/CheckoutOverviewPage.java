package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

/**
 * Checkout Overview Page Object
 */
public class CheckoutOverviewPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "summary_total_label")
    private WebElement totalPrice;

    @Step("Verify checkout overview page is displayed")
    public boolean isCheckoutOverviewPageDisplayed() {
        return isElementDisplayed(pageTitle) && 
               getElementText(pageTitle).contains("Overview");
    }

    @Step("Get total price")
    public String getTotalPrice() {
        return getElementText(totalPrice);
    }

    @Step("Finish order")
    public CheckoutCompletePage finishOrder() {
        clickElement(finishButton);
        return new CheckoutCompletePage();
    }
}