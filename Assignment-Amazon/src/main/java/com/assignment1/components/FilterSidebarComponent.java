package com.assignment1.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class FilterSidebarComponent {

    private final ProductListingComponent productListingComponent = new ProductListingComponent();

    public void applyCheckboxFilter(String filterText) {

        SelenideElement checkboxIcon = $x("//span[normalize-space()='" + filterText + "']" + "/preceding-sibling::div" + "//i[contains(@class,'a-icon-checkbox')]");

        checkboxIcon.scrollIntoView(true).shouldBe(visible).click();

        productListingComponent.verifyProductListingLoaded();
    }
}
