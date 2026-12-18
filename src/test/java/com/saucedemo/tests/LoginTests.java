package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "TC-01 Valid user can log in")
    public void validUserCanLogin() {
        ProductsPage productsPage = new LoginPage(driver).open().loginAs(STANDARD_USER, PASSWORD);

        Assert.assertEquals(productsPage.getTitle(), "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(description = "TC-02 Locked out user sees an error")
    public void lockedOutUserSeesError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginAs(LOCKED_USER, PASSWORD);

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(description = "TC-03 Wrong password shows an error")
    public void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginAs(STANDARD_USER, "wrong_password");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }
}
