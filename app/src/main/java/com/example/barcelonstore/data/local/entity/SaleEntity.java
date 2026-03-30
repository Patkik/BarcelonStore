package com.example.barcelonstore.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sales")
public class SaleEntity {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private String itemsSnapshot;
    private int totalItems;
    private long subtotalMinor;
    private long discountMinor;
    private long totalMinor;
    private String paymentMethod;
    private long createdAt;

    public SaleEntity(
            String itemsSnapshot,
            int totalItems,
            long subtotalMinor,
            long discountMinor,
            long totalMinor,
            String paymentMethod,
            long createdAt
    ) {
        this.itemsSnapshot = itemsSnapshot;
        this.totalItems = totalItems;
        this.subtotalMinor = subtotalMinor;
        this.discountMinor = discountMinor;
        this.totalMinor = totalMinor;
        this.paymentMethod = paymentMethod;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getItemsSnapshot() {
        return itemsSnapshot;
    }

    public void setItemsSnapshot(String itemsSnapshot) {
        this.itemsSnapshot = itemsSnapshot;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        this.totalItems = totalItems;
    }

    public long getSubtotalMinor() {
        return subtotalMinor;
    }

    public void setSubtotalMinor(long subtotalMinor) {
        this.subtotalMinor = subtotalMinor;
    }

    public long getDiscountMinor() {
        return discountMinor;
    }

    public void setDiscountMinor(long discountMinor) {
        this.discountMinor = discountMinor;
    }

    public long getTotalMinor() {
        return totalMinor;
    }

    public void setTotalMinor(long totalMinor) {
        this.totalMinor = totalMinor;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
}