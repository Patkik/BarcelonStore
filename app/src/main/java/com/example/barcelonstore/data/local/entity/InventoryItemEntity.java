package com.example.barcelonstore.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "inventory_items")
public class InventoryItemEntity {
    @PrimaryKey
    @NonNull
    private String id;
    private String name;
    private int stockCount;
    private long unitPriceMinor;

    public InventoryItemEntity(@NonNull String id, String name, int stockCount, long unitPriceMinor) {
        this.id = id;
        this.name = name;
        this.stockCount = stockCount;
        this.unitPriceMinor = unitPriceMinor;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStockCount() {
        return stockCount;
    }

    public void setStockCount(int stockCount) {
        this.stockCount = stockCount;
    }

    public long getUnitPriceMinor() {
        return unitPriceMinor;
    }

    public void setUnitPriceMinor(long unitPriceMinor) {
        this.unitPriceMinor = unitPriceMinor;
    }
}