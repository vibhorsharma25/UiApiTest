package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

/**
 * Checkout Complete Page Object
 */
public class CheckoutCompletePage extends BasePage {

    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    @FindBy(className = "complete-text")
    private WebElement completeText;

    @Step("Verify order completion")
    public boolean isOrderComplete() {
        return isElementDisplayed(completeHeader) && 
               getElementText(completeHeader).equals("Thank you for your order!");
    }

    @Step("Get completion message")
    public String getCompletionMessage() {
        return getElementText(completeText);
    }
}