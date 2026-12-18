package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout step one: "Your Information" */
public class CheckoutInfoPage extends BasePage {

    private final By firstNameField = dataTest("firstName");
    private final By lastNameField = dataTest("lastName");
    private final By postalCodeField = dataTest("postalCode");
    private final By continueButton = dataTest("continue");
    private final By errorMessage = dataTest("error");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutOverviewPage fillInfoAndContinue(String firstName, String lastName, String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
