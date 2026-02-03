package com.assignment1.pages;

import com.assignment1.components.SearchComponent;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class HomePage {

    private final SelenideElement searchInput = $("input#twotabsearchtextbox");
    private final SearchComponent searchComponent = new SearchComponent();

    private void handleContinueShoppingIfPresent() {

        ElementsCollection buttons = $$x("//button[normalize-space()='Continue shopping']");

        if (!buttons.isEmpty()) {
            buttons.first().shouldBe(visible, Duration.ofSeconds(3)).click();
        }
    }

    public void verifyHomePageLoaded() {
        handleContinueShoppingIfPresent();
        searchInput.shouldBe(visible);
    }

    public CartPage goToCart() {
        SelenideElement cartIcon = $x("//a[@id='nav-cart']");
        cartIcon.shouldBe(visible).click();
        return new CartPage();
    }

    public SearchResultsPage searchForProduct(String productName) {
        verifyHomePageLoaded();
        searchComponent.searchForProduct(productName);
        return new SearchResultsPage();
    }
}
