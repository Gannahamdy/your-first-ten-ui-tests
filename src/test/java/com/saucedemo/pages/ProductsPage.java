package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    private final By pageTitle = dataTest("title");
    private final By sortDropdown = dataTest("product-sort-container");
    private final By productPrices = dataTest("inventory-item-price");
    private final By cartBadge = dataTest("shopping-cart-badge");
    private final By cartLink = dataTest("shopping-cart-link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = dataTest("logout-sidebar-link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    /** Options on the site: "Name (A to Z)", "Name (Z to A)", "Price (low to high)", "Price (high to low)" */
    public void sortBy(String visibleText) {
        new Select(find(sortDropdown)).selectByVisibleText(visibleText);
    }

    public List<Double> getAllPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement price : driver.findElements(productPrices)) {
            prices.add(Double.parseDouble(price.getText().replace("$", "")));
        }
        return prices;
    }

    /** Product names are links on the page, so I find them by their text (what the user sees). */
    public ProductDetailsPage openProduct(String productName) {
        click(By.linkText(productName));
        return new ProductDetailsPage(driver);
    }

    /** Example: "Sauce Labs Backpack" -> button data-test="add-to-cart-sauce-labs-backpack" */
    public void addToCart(String productName) {
        click(dataTest("add-to-cart-" + toId(productName)));
    }

    public void removeFromCart(String productName) {
        click(dataTest("remove-" + toId(productName)));
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage(driver);
    }

    private String toId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }
}
