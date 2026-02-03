package com.assignment1.pages;

import com.assignment1.components.FilterSidebarComponent;
import com.assignment1.components.ProductListingComponent;

import java.util.List;

public class SearchResultsPage {

    private final ProductListingComponent productListingComponent = new ProductListingComponent();
    private final FilterSidebarComponent filterSidebarComponent = new FilterSidebarComponent();


    public void verifyResultsPageLoaded() {
        productListingComponent.verifyProductListingLoaded();
    }


    public int getProductCountOnFirstPage() {
        verifyResultsPageLoaded();
        return productListingComponent.getProductCountOnFirstPage();
    }

    public void applyFilters(List<String> filters) {
        verifyResultsPageLoaded();
        for (String filter : filters) {
            filterSidebarComponent.applyCheckboxFilter(filter);
        }
    }

    public ProductDetailsPage selectProductBelowPrice(int maxPrice) {
        verifyResultsPageLoaded();
        return productListingComponent.selectProductByPriceLessThan(maxPrice);
    }
}
