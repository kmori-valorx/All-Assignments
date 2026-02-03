package com.assignment1.pages;

import com.assignment1.models.CartProductDetails;
import com.codeborne.selenide.SelenideElement;
import static com.assignment1.utils.PriceUtils.normalizePrice;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class CartPage {

    private final SelenideElement cartTitle = $x("//span[@class='a-truncate-cut']");

    private final SelenideElement cartPrice = $x("//span[contains(@class,'sc-price')]");

    private final SelenideElement proceedToBuyButton = $x("//input[@name='proceedToRetailCheckout']");

    public void verifyCartPageLoaded() {
        proceedToBuyButton.shouldBe(visible);
    }

    public CartProductDetails getCartProductDetails() {
        verifyCartPageLoaded();

        CartProductDetails details = new CartProductDetails();

        details.setTitle(cartTitle.getText().trim());
        details.setCurrentPrice(normalizePrice(cartPrice.getText()));

        return details;
    }

    public PaymentPage proceedToCheckout() {
        proceedToBuyButton.shouldBe(visible).click();
        return new PaymentPage();
    }
}
