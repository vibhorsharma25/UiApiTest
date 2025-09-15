package com.company.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import io.qameta.allure.Step;

/**
 * Checkout Page Object
 */
public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @Step("Verify checkout page is displayed")
    public boolean isCheckoutPageDisplayed() {
        return isElementDisplayed(pageTitle) && 
               getElementText(pageTitle).contains("Checkout");
    }

    @Step("Fill checkout information")
    public CheckoutPage fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(postalCodeField, postalCode);
        return this;
    }

    @Step("Continue to overview")
    public CheckoutOverviewPage continueToOverview() {
        clickElement(continueButton);
        return new CheckoutOverviewPage();
    }
}