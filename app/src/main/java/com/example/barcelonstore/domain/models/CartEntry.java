package com.example.barcelonstore.domain.models;

public class CartEntry {
    private final String itemId;
    private final String name;
    private final long unitPriceMinor;
    private final int quantity;
    private final int availableStock;

    public CartEntry(String itemId, String name, long unitPriceMinor, int quantity, int availableStock) {
        this.itemId = itemId;
        this.name = name;
        this.unitPriceMinor = unitPriceMinor;
        this.quantity = quantity;
        this.availableStock = availableStock;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public long getUnitPriceMinor() {
        return unitPriceMinor;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAvailableStock() {
        return availableStock;
    }
}