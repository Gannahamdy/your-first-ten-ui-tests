package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTests extends BaseTest {

    @Test(description = "TC-06 Add a product to the cart")
    public void addProductToCart() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addToCart("Sauce Labs Backpack");

        Assert.assertEquals(productsPage.getCartBadgeCount(), "1");

        CartPage cartPage = productsPage.openCart();
        Assert.assertEquals(cartPage.getItemNames(), List.of("Sauce Labs Backpack"));
    }

    @Test(description = "TC-07 Remove a product from the cart")
    public void removeProductFromCart() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.addToCart("Sauce Labs Backpack");
        productsPage.removeFromCart("Sauce Labs Backpack");

        Assert.assertFalse(productsPage.isCartBadgeDisplayed());

        CartPage cartPage = productsPage.openCart();
        Assert.assertTrue(cartPage.getItemNames().isEmpty());
    }
}
