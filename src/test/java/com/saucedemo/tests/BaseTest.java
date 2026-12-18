package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * Opens a new Chrome before every test and closes it after.
 * Every test starts clean, so tests do not depend on each other.
 */
public class BaseTest {

    // Public demo users, shown on the SauceDemo login page
    protected static final String STANDARD_USER = "standard_user";
    protected static final String LOCKED_USER = "locked_out_user";
    protected static final String PASSWORD = "secret_sauce";

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Run without a window: mvn test -Dheadless=true
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1400,900");

        // Stop Chrome's "change your password" popup, it covers the page after login
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        // Selenium Manager downloads the right chromedriver by itself
        driver = new ChromeDriver(options);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Shortcut for tests that need to start already logged in. */
    protected ProductsPage loginAsStandardUser() {
        return new LoginPage(driver).open().loginAs(STANDARD_USER, PASSWORD);
    }
}
