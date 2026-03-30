package com.example.barcelonstore.domain.usecases;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutSummary;

import java.util.List;

public class CalculateCheckoutTotalUseCase {
    public CheckoutSummary execute(List<CartEntry> cartEntries, long bargainDiscountMinor) {
        long subtotalMinor = 0;
        int totalItems = 0;
        for (CartEntry entry : cartEntries) {
            subtotalMinor += entry.getUnitPriceMinor() * entry.getQuantity();
            totalItems += entry.getQuantity();
        }
        long safeDiscountMinor = Math.max(0L, bargainDiscountMinor);
        if (safeDiscountMinor > subtotalMinor) {
            safeDiscountMinor = subtotalMinor;
        }
        long totalMinor = subtotalMinor - safeDiscountMinor;
        return new CheckoutSummary(subtotalMinor, safeDiscountMinor, totalMinor, totalItems);
    }
}