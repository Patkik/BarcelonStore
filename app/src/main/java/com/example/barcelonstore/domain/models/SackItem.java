package com.example.barcelonstore.domain.models;

public class SackItem {
    private String id;
    private String name;
    private int stockCount;
    private double defaultPrice;
    private String imageUrl;

    public SackItem() {
    }

    public SackItem(String id, String name, int stockCount, double defaultPrice, String imageUrl) {
        this.id = id;
        this.name = name;
        this.stockCount = stockCount;
        this.defaultPrice = defaultPrice;
        this.imageUrl = imageUrl;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStockCount() { return stockCount; }
    public void setStockCount(int stockCount) { this.stockCount = stockCount; }

    public double getDefaultPrice() { return defaultPrice; }
    public void setDefaultPrice(double defaultPrice) { this.defaultPrice = defaultPrice; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
