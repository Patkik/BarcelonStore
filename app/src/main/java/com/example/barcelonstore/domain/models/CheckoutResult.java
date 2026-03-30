package com.example.barcelonstore.domain.models;

public class CheckoutResult {
    public enum FailureCategory {
        NONE,
        VALIDATION,
        STORAGE,
        UNKNOWN
    }

    private final boolean success;
    private final FailureCategory failureCategory;
    private final CheckoutValidationResult.ValidationErrorCode validationErrorCode;
    private final String itemName;

    public CheckoutResult(
            boolean success,
            FailureCategory failureCategory,
            CheckoutValidationResult.ValidationErrorCode validationErrorCode,
            String itemName
    ) {
        this.success = success;
        this.failureCategory = failureCategory;
        this.validationErrorCode = validationErrorCode;
        this.itemName = itemName;
    }

    public static CheckoutResult success() {
        return new CheckoutResult(true, FailureCategory.NONE, CheckoutValidationResult.ValidationErrorCode.NONE, null);
    }

    public static CheckoutResult validation(CheckoutValidationResult.ValidationErrorCode errorCode, String itemName) {
        return new CheckoutResult(false, FailureCategory.VALIDATION, errorCode, itemName);
    }

    public static CheckoutResult storageFailure() {
        return new CheckoutResult(false, FailureCategory.STORAGE, CheckoutValidationResult.ValidationErrorCode.NONE, null);
    }

    public static CheckoutResult unknownFailure() {
        return new CheckoutResult(false, FailureCategory.UNKNOWN, CheckoutValidationResult.ValidationErrorCode.NONE, null);
    }

    public boolean isSuccess() {
        return success;
    }

    public FailureCategory getFailureCategory() {
        return failureCategory;
    }

    public CheckoutValidationResult.ValidationErrorCode getValidationErrorCode() {
        return validationErrorCode;
    }

    public String getItemName() {
        return itemName;
    }
}