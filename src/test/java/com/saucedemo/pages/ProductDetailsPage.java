package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By productName = dataTest("inventory-item-name");
    private final By productPrice = dataTest("inventory-item-price");
    private final By backButton = dataTest("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public ProductsPage backToProducts() {
        click(backButton);
        return new ProductsPage(driver);
    }
}
