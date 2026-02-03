package com.assignment1.models;

public class CartProductDetails {

    private String title;
    private String currentPrice;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(String currentPrice) {
        this.currentPrice = currentPrice;
    }

    @Override
    public String toString() {
        return
                "Title        : " + title + "\n" +
                        "CurrentPrice : " + currentPrice;
    }
}
