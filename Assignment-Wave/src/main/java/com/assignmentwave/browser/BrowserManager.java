package com.assignmentwave.browser;

import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;

import static com.codeborne.selenide.Selenide.open;

public class BrowserManager {

    private BrowserManager() {}

    public static void openBrowser() {

        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 10000;
        Configuration.browserSize = null;

        String profilePath = Paths.get(System.getProperty("user.dir"), "wave-test-profile").toAbsolutePath().toString();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=" + profilePath);
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");
//        options.addArguments("--disable-blink-features=AutomationControlled");

        Configuration.browserCapabilities = options;

        open("chrome-extension://ohcoefencilnoemlaalkppibcfinkmol/index.html#/dashboard");
    }
}