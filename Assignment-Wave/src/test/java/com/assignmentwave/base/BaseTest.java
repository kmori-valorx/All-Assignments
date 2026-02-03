package com.assignmentwave.base;

import com.assignmentwave.browser.BrowserManager;
import com.assignmentwave.pages.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    protected GridPage gridPage;
    protected FieldPickerPage fieldPickerPage;

    @BeforeClass
    public void setUp() {
        BrowserManager.openBrowser();
        gridPage = new GridPage();
        fieldPickerPage = new FieldPickerPage();
    }

    @AfterClass
    public void tearDown() {
         closeWebDriver();
    }
}