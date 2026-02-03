package com.assignment1.utils;

public class PriceUtils {

    public static String normalizePrice(String rawPrice) {
        if (rawPrice == null || rawPrice.isEmpty()) {
            return "N/A";
        }

        return rawPrice.replaceAll("[^0-9.]", "").split("\\.")[0];
    }
}
