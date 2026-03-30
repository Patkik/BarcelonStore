package com.example.barcelonstore.domain.usecases;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutValidationResult;

import java.util.List;

public class ValidateCheckoutUseCase {
    public CheckoutValidationResult execute(List<CartEntry> cartEntries) {
        if (cartEntries == null || cartEntries.isEmpty()) {
            return CheckoutValidationResult.invalid(
                    CheckoutValidationResult.ValidationErrorCode.EMPTY_CART,
                    null
            );
        }

        for (CartEntry entry : cartEntries) {
            if (entry.getQuantity() <= 0) {
                return CheckoutValidationResult.invalid(
                        CheckoutValidationResult.ValidationErrorCode.INVALID_QUANTITY,
                        entry.getName()
                );
            }
            if (entry.getQuantity() > entry.getAvailableStock()) {
                return CheckoutValidationResult.invalid(
                        CheckoutValidationResult.ValidationErrorCode.EXCEEDS_STOCK,
                        entry.getName()
                );
            }
        }

        return CheckoutValidationResult.ok();
    }
}