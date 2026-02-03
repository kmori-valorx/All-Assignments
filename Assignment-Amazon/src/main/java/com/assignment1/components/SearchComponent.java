package com.assignment1.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchComponent {

    private final SelenideElement searchInput = $("input#twotabsearchtextbox");
    private final SelenideElement searchButton = $("#nav-search-submit-button");

    public void searchForProduct(String searchKeyword) {

        searchInput.shouldBe(visible);
        searchInput.clear();
        searchInput.setValue(searchKeyword);
        searchButton.click();
    }
}