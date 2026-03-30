package com.example.barcelonstore.domain.models;

public class CheckoutValidationResult {
    public enum ValidationErrorCode {
        NONE,
        EMPTY_CART,
        INVALID_QUANTITY,
        EXCEEDS_STOCK
    }

    private final boolean valid;
    private final ValidationErrorCode errorCode;
    private final String itemName;

    public CheckoutValidationResult(boolean valid, ValidationErrorCode errorCode, String itemName) {
        this.valid = valid;
        this.errorCode = errorCode;
        this.itemName = itemName;
    }

    public static CheckoutValidationResult ok() {
        return new CheckoutValidationResult(true, ValidationErrorCode.NONE, null);
    }

    public static CheckoutValidationResult invalid(ValidationErrorCode errorCode, String itemName) {
        return new CheckoutValidationResult(false, errorCode, itemName);
    }

    public boolean isValid() {
        return valid;
    }

    public ValidationErrorCode getErrorCode() {
        return errorCode;
    }

    public String getItemName() {
        return itemName;
    }
}