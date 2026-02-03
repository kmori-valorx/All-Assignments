package com.assignment1.models;

public class PdpProductDetails {

    private String title;
    private String brand;
    private String currentPrice;
    private String mrp;
    private String discount;
    private boolean inStock;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(String currentPrice) {
        this.currentPrice = currentPrice;
    }

    public void setMrp(String mrp) {
        this.mrp = mrp;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }


    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return
                "Title        : " + title + "\n" +
                        "Brand        : " + brand + "\n" +
                        "CurrentPrice : " + currentPrice + "\n" +
                        "MRP          : " + mrp + "\n" +
                        "Discount     : " + discount + "\n" +
                        "In Stock     : " + inStock;
    }
}
