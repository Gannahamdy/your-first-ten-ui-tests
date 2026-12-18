package com.saucedemo.tests;

import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutInfoPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    @Test(description = "TC-08 Complete a checkout")
    public void completeCheckout() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addToCart("Sauce Labs Backpack");

        CheckoutCompletePage completePage = productsPage.openCart()
                .clickCheckout()
                .fillInfoAndContinue("Ahmed", "Tarek", "12345")
                .clickFinish();

        Assert.assertEquals(completePage.getCompleteMessage(), "Thank you for your order!");
    }

    @Test(description = "TC-09 Checkout without first name shows an error")
    public void checkoutWithoutFirstNameShowsError() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addToCart("Sauce Labs Backpack");

        CheckoutInfoPage infoPage = productsPage.openCart().clickCheckout();
        infoPage.fillInfoAndContinue("", "Tarek", "12345");

        Assert.assertEquals(infoPage.getErrorMessage(), "Error: First Name is required");
    }
}
