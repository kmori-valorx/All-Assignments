package com.assignment1.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    private final SelenideElement emailInput = $x("//input[@id='ap_email_login']");

    private final SelenideElement continueButton = $x("//input[@type='submit']");

    private final SelenideElement passwordInput = $x("//input[@id='ap_password']");

    private final SelenideElement signInButton = $x("//input[@id='signInSubmit']");

    public HomePage login(String email, String password) {

        emailInput.shouldBe(visible).setValue(email);
        continueButton.click();

        passwordInput.shouldBe(visible).setValue(password);
        signInButton.click();

        return new HomePage();
    }
}
