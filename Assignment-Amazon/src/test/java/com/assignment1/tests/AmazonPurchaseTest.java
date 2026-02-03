package com.assignment1.tests;

import com.assignment1.base.BaseTest;
import com.assignment1.models.CartProductDetails;
import com.assignment1.models.PdpProductDetails;
import com.assignment1.validators.ProductValidator;
import org.testng.annotations.Test;

import java.util.List;

public class AmazonPurchaseTest extends BaseTest {

    @Test
    public void purchaseWatchFlow() {

        searchResultsPage = homePage.searchForProduct("Watches for Men");

        int productCount = searchResultsPage.getProductCountOnFirstPage();
        System.out.println("Total watches on first page: " + productCount);

        searchResultsPage.applyFilters(List.of("Leather", "Analogue"));
        productDetailsPage = searchResultsPage.selectProductBelowPrice(10000);

        PdpProductDetails pdpDetails = productDetailsPage.getProductDetails();
        System.out.println("PDP Product Details:");
        System.out.println(pdpDetails);

        productDetailsPage.addToCart();

        loginPage = productDetailsPage.buyNow();
        homePage = loginPage.login(email, password);
        cartPage = homePage.goToCart();

        CartProductDetails cartDetails = cartPage.getCartProductDetails();
        System.out.println("Cart Product Details:");
        System.out.println(cartDetails);

        ProductValidator.comparePdpAndCart(pdpDetails, cartDetails);

        paymentPage = cartPage.proceedToCheckout();
        paymentPage.takeScreenshot();
    }
}
