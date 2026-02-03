package com.assignment1.validators;

import com.assignment1.models.CartProductDetails;
import com.assignment1.models.PdpProductDetails;
import org.testng.Assert;

public class ProductValidator {

    public static void comparePdpAndCart(PdpProductDetails pdp, CartProductDetails cart) {

        Assert.assertTrue(
                cart.getTitle().toLowerCase().contains(pdp.getTitle().substring(0, Math.min(15, pdp.getTitle().length())).toLowerCase()), "Product title mismatch between PDP and Cart"
        );

        Assert.assertEquals(
                cart.getCurrentPrice(), pdp.getCurrentPrice(), "Product price mismatch between PDP and Cart"
        );
    }
}
