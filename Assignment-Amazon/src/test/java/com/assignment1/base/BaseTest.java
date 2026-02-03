package com.assignment1.base;

import com.assignment1.browser.BrowserManager;
import com.assignment1.core.Base;
import com.assignment1.config.ConfigManager;
import com.assignment1.pages.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import static com.assignment1.core.Base.initializeBrowser;
import static com.codeborne.selenide.Selenide.*;

public class BaseTest {

    protected HomePage homePage;
    protected SearchResultsPage searchResultsPage;
    protected ProductDetailsPage productDetailsPage;
    protected LoginPage loginPage;
    protected CartPage cartPage;
    protected PaymentPage paymentPage;

    protected String email;
    protected String password;

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(String browser) {

        if (browser == null || browser.isEmpty()) {
            browser = ConfigManager.getBrowser();
        }

        initializeBrowser(browser);
        open(ConfigManager.getAppUrl());
        BrowserManager.setFullScreen();

        email = ConfigManager.getEmail();
        password = ConfigManager.getPassword();

        initializePages();
    }

    private void initializePages() {
        homePage = new HomePage();
        searchResultsPage = new SearchResultsPage();
        productDetailsPage = new ProductDetailsPage();
        loginPage = new LoginPage();
        cartPage = new CartPage();
        paymentPage = new PaymentPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
