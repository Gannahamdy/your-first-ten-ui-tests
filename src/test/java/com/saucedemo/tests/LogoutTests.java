package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTests extends BaseTest {

    @Test(description = "TC-10 User can log out")
    public void userCanLogout() {
        ProductsPage productsPage = loginAsStandardUser();
        LoginPage loginPage = productsPage.logout();

        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }
}
