package com.assignment1.browser;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;

public class BrowserManager {

    public static void openBrowser(String browserName) {

        String browser = (browserName == null || browserName.isBlank())
                ? "chrome"
                : browserName.toLowerCase();

        switch (browser) {
            case "chrome":
            case "edge":
            case "firefox":
                Configuration.browser = browser;
                break;
            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browserName
                );
        }
        Configuration.browserSize = null;
        Configuration.timeout = 10000;
        Configuration.pageLoadTimeout = 20000;
        Configuration.screenshots = false;

    }


    public static void setFullScreen() {
        WebDriverRunner.getWebDriver().manage().window().maximize();
    }
}
