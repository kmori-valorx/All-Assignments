package com.assignmentwave.tests;

import com.assignmentwave.base.BaseTest;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.title;

public class SmokeTest extends BaseTest {

    @Test
    public void verifyBrowserLaunch() {

        String pageTitle = title();
        System.out.println("Current Page Title: " + pageTitle);
    }
}