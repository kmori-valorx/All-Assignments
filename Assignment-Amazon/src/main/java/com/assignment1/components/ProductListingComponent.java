package com.assignment1.components;

import com.assignment1.pages.ProductDetailsPage;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.$$;

public class ProductListingComponent {

    private final ElementsCollection productCards = $$("div[data-component-type='s-search-result']");

    public void verifyProductListingLoaded() {
        productCards.first().shouldBe(visible);
    }

    public int getProductCountOnFirstPage() {
        verifyProductListingLoaded();

        int count = 0;
        for (SelenideElement productCard : productCards) {
            if (!isSponsoredProduct(productCard)) {
                count++;
            }
        }
        return count;
    }

    public ProductDetailsPage selectProductByPriceLessThan(int maxPrice) {

        verifyProductListingLoaded();

        for (SelenideElement productCard : productCards) {

            if (isSponsoredProduct(productCard)) {
                continue;
            }

            SelenideElement priceElement = productCard.$("span.a-price-whole");

            if (!priceElement.exists()) {
                continue;
            }

            int productPrice = parsePrice(priceElement.getText());

            System.out.println("Found price: " + productPrice);

            if (productPrice < maxPrice) {

                productCard.$x(".//a[.//h2]").scrollIntoView(true).shouldBe(visible).click();
                switchTo().window(1);

                return new ProductDetailsPage();
            }
        }

        throw new RuntimeException("No product found below price: " + maxPrice);
    }

    private boolean isSponsoredProduct(SelenideElement productCard) {
        return productCard.$x(".//span[normalize-space()='Sponsored']").exists();
    }

    private int parsePrice(String priceText) {
        return Integer.parseInt(priceText.replace(",", "").trim());
    }
}
