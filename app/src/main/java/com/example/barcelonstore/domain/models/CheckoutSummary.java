package com.example.barcelonstore.domain.models;

public class CheckoutSummary {
    private final long subtotalMinor;
    private final long bargainDiscountMinor;
    private final long totalMinor;
    private final int totalItems;

    public CheckoutSummary(long subtotalMinor, long bargainDiscountMinor, long totalMinor, int totalItems) {
        this.subtotalMinor = subtotalMinor;
        this.bargainDiscountMinor = bargainDiscountMinor;
        this.totalMinor = totalMinor;
        this.totalItems = totalItems;
    }

    public long getSubtotalMinor() {
        return subtotalMinor;
    }

    public long getBargainDiscountMinor() {
        return bargainDiscountMinor;
    }

    public long getTotalMinor() {
        return totalMinor;
    }

    public int getTotalItems() {
        return totalItems;
    }
}