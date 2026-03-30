package com.example.barcelonstore.domain.usecases;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.CheckoutValidationResult;
import com.example.barcelonstore.domain.repositories.PosRepository;

import java.util.List;

public class ProcessCheckoutUseCase {
    private final PosRepository repository;
    private final ValidateCheckoutUseCase validateCheckoutUseCase;
    private final CalculateCheckoutTotalUseCase calculateCheckoutTotalUseCase;

    public ProcessCheckoutUseCase(
            PosRepository repository,
            ValidateCheckoutUseCase validateCheckoutUseCase,
            CalculateCheckoutTotalUseCase calculateCheckoutTotalUseCase
    ) {
        this.repository = repository;
        this.validateCheckoutUseCase = validateCheckoutUseCase;
        this.calculateCheckoutTotalUseCase = calculateCheckoutTotalUseCase;
    }

    public CheckoutResult execute(List<CartEntry> cartEntries, long bargainDiscountMinor) {
        CheckoutValidationResult validationResult = validateCheckoutUseCase.execute(cartEntries);
        if (!validationResult.isValid()) {
            return CheckoutResult.validation(validationResult.getErrorCode(), validationResult.getItemName());
        }

        CheckoutSummary summary = calculateCheckoutTotalUseCase.execute(cartEntries, bargainDiscountMinor);
        return repository.processCheckout(cartEntries, summary);
    }
}