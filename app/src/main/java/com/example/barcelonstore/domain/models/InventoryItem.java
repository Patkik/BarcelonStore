package com.example.barcelonstore.domain.models;

public class InventoryItem {
    private final String id;
    private final String name;
    private final int stockCount;
    private final long unitPriceMinor;

    public InventoryItem(String id, String name, int stockCount, long unitPriceMinor) {
        this.id = id;
        this.name = name;
        this.stockCount = stockCount;
        this.unitPriceMinor = unitPriceMinor;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getStockCount() {
        return stockCount;
    }

    public long getUnitPriceMinor() {
        return unitPriceMinor;
    }
}