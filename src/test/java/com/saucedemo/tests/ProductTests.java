package com.saucedemo.tests;

import com.saucedemo.pages.ProductDetailsPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SauceDemo has no search box, so "search" here means finding products:
 * sorting the list and opening one product.
 */
public class ProductTests extends BaseTest {

    @Test(description = "TC-04 Sort by price low to high")
    public void sortByPriceLowToHigh() {
        ProductsPage productsPage = loginAsStandardUser();
        productsPage.sortBy("Price (low to high)");

        List<Double> pricesOnPage = productsPage.getAllPrices();
        List<Double> sortedPrices = new ArrayList<>(pricesOnPage);
        Collections.sort(sortedPrices);

        Assert.assertEquals(pricesOnPage, sortedPrices);
    }

    @Test(description = "TC-05 Open a product and see its details")
    public void openProductDetails() {
        ProductsPage productsPage = loginAsStandardUser();
        ProductDetailsPage detailsPage = productsPage.openProduct("Sauce Labs Backpack");

        Assert.assertEquals(detailsPage.getProductName(), "Sauce Labs Backpack");
        Assert.assertEquals(detailsPage.getProductPrice(), "$29.99");
    }
}
