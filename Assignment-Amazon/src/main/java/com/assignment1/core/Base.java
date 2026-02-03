package com.assignment1.core;

import com.assignment1.browser.BrowserManager;

public class Base {

    public static void initializeBrowser(String browser) {
        BrowserManager.openBrowser(browser);
    }
}
