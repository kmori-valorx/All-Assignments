package com.assignment1.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class PaymentPage {

    private final SelenideElement paymentHeader = $x("//a[@id='nav-checkout-title-header-text']");

    public void verifyPaymentPageLoaded() {
        paymentHeader.shouldBe(visible);
    }

    public void takeScreenshot() {
        verifyPaymentPageLoaded();

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName = "PaymentPage_" + timestamp + ".png";

        try {
            File src = ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.FILE);
            File destination = new File("build/screenshots/" + screenshotName);

            destination.getParentFile().mkdirs();
            Files.copy(src.toPath(), destination.toPath());

            System.out.println("Payment page screenshot saved at: " + destination.getAbsolutePath());

        } catch (Exception e) {
            throw new RuntimeException("Failed to capture payment page screenshot", e);
        }
    }
}
