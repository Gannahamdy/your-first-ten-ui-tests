# Your First Ten UI Tests — SauceDemo

My first UI automation project: **10 end-to-end tests** for the demo shop [SauceDemo](https://www.saucedemo.com), written with **Selenium + Java + TestNG** using the **Page Object Model**.

## What is tested
| # | Test | Area |
|---|---|---|
| TC-01 | Valid user can log in | Login |
| TC-02 | Locked out user sees an error | Login |
| TC-03 | Wrong password shows an error | Login |
| TC-04 | Sort products by price low to high | Search / products |
| TC-05 | Open a product and see its name and price | Search / products |
| TC-06 | Add a product to the cart | Cart |
| TC-07 | Remove a product from the cart | Cart |
| TC-08 | Complete a checkout | Checkout |
| TC-09 | Checkout without first name shows an error | Checkout |
| TC-10 | User can log out | Logout |

> SauceDemo has no search box, so for "search" I test sorting the product list and opening a product.

## Setup (about 2 minutes)
You need:
- **Java 17 or newer** → check with `java -version`
- **Maven** → check with `mvn -v` (on Mac: `brew install maven`)
- **Google Chrome**

You do **not** need to download chromedriver. Selenium Manager downloads the right one by itself.

## Run the tests
```bash
git clone https://github.com/Gannahamdy/your-first-ten-ui-tests.git
cd your-first-ten-ui-tests
mvn test
```

Run without opening a browser window:
```bash
mvn test -Dheadless=true
```

Run only one class:
```bash
mvn test -Dtest=LoginTests
```

The report is saved in `target/surefire-reports/index.html`.

## Project structure
```
src/test/java/com/saucedemo/
├── pages/                  # Page Objects: locators + actions, NO assertions
│   ├── BasePage.java
│   ├── LoginPage.java
│   ├── ProductsPage.java
│   ├── ProductDetailsPage.java
│   ├── CartPage.java
│   ├── CheckoutInfoPage.java
│   ├── CheckoutOverviewPage.java
│   └── CheckoutCompletePage.java
└── tests/                  # Tests: steps + assertions
    ├── BaseTest.java       # opens and closes Chrome for every test
    ├── LoginTests.java
    ├── ProductTests.java
    ├── CartTests.java
    ├── CheckoutTests.java
    └── LogoutTests.java
src/test/resources/testng.xml
```

## Locator strategy
1. **`data-test` attribute first**, e.g. `[data-test='login-button']`. The developers added it for testing, so it does not change when the design changes.
2. **Visible text** for links, e.g. `By.linkText("Sauce Labs Backpack")`. This is what the user sees.
3. **`id`** only when there is no `data-test` (the menu button).
4. **No long CSS paths or XPath** like `div > div:nth-child(3) > button`. They break when the layout changes.

Selenium does not have role/label locators like Playwright, so `data-test` is the closest stable choice.

## Rules I followed
- Page classes **never** use `Assert`. All checks are inside the test classes.
- Every test opens a **new browser** and logs in by itself, so tests can run in any order.
- I use **explicit waits** (`WebDriverWait`) in `BasePage` instead of `Thread.sleep`.

## What I learned
- Page Object Model keeps locators in one place. If a button changes, I fix one file, not ten tests.
- Good locators matter more than anything else. `data-test` made my tests stable.
- Waiting for elements the right way removes most "flaky" failures.
- My cart tests failed sometimes with `StaleElementReferenceException`. The site redraws the cart badge after a click, so the element I found was old. I fixed it by making my wait ignore stale elements and try again, not by adding `Thread.sleep`.

## Results
All 10 tests pass on Chrome (headless and with a window). Tested on 30 Nov 2026 with Selenium 4.54.0, TestNG 7.12.0 and Java 25.
