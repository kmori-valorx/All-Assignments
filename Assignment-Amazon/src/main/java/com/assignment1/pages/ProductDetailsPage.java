package com.assignment1.pages;

import com.assignment1.models.PdpProductDetails;
import com.codeborne.selenide.SelenideElement;
import static com.assignment1.utils.PriceUtils.normalizePrice;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ProductDetailsPage {

    private final SelenideElement productTitle = $("#productTitle");
    private final SelenideElement brand = $("#bylineInfo");
    private final SelenideElement price = $("span.a-price-whole");
    private final SelenideElement mrp = $("span.a-text-price");
    private final SelenideElement discount = $("span[class*='savingsPercentage']");
    private final SelenideElement availability = $("#availability");
    private final SelenideElement addToCartButton = $("#add-to-cart-button");
    private final SelenideElement buyNowButton = $x("//input[@name='proceedToRetailCheckout']");

    public void verifyProductPageLoaded() {
        productTitle.shouldBe(visible);
    }

    private void handleOptionalWarrantyPopup() {

        SelenideElement noThanksButton = $x("//button[normalize-space()='No thanks'] | " + "//input[@aria-labelledby='attachSiNoCoverage-announce']");

        if (noThanksButton.exists()) {
            noThanksButton.shouldBe(visible).scrollIntoView(true).click();
        }
    }

    public PdpProductDetails getProductDetails() {
        verifyProductPageLoaded();

        PdpProductDetails details = new PdpProductDetails();

        details.setTitle(productTitle.getText());
        details.setBrand(brand.exists() ? brand.getText() : "N/A");
        details.setCurrentPrice(price.exists() ? normalizePrice(price.getText()) : "N/A");
        details.setMrp(mrp.exists() ? normalizePrice(mrp.getText()) : "N/A");
        details.setDiscount(discount.exists() ? discount.getText().trim() : "N/A");
        details.setInStock(availability.exists() && !availability.getText().toLowerCase().contains("unavailable"));

        return details;
    }

    public CartPage addToCart() {
        addToCartButton.shouldBe(visible).click();
        handleOptionalWarrantyPopup();
        return new CartPage();

    }

    public LoginPage buyNow() {
        buyNowButton.shouldBe(visible).click();
        return new LoginPage();
    }
}
