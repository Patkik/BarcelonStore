package com.example.barcelonstore.domain.usecases;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutValidationResult;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ValidateCheckoutUseCaseTest {

    @Test
    public void execute_returnsInvalidWhenCartIsEmpty() {
        ValidateCheckoutUseCase useCase = new ValidateCheckoutUseCase();

        CheckoutValidationResult result = useCase.execute(new ArrayList<>());

        assertFalse(result.isValid());
        assertEquals(CheckoutValidationResult.ValidationErrorCode.EMPTY_CART, result.getErrorCode());
    }

    @Test
    public void execute_returnsInvalidWhenQuantityExceedsStock() {
        ValidateCheckoutUseCase useCase = new ValidateCheckoutUseCase();
        List<CartEntry> cartEntries = Arrays.asList(
            new CartEntry("rice", "Rice Sack", 10000L, 5, 2)
        );

        CheckoutValidationResult result = useCase.execute(cartEntries);

        assertFalse(result.isValid());
        assertEquals(CheckoutValidationResult.ValidationErrorCode.EXCEEDS_STOCK, result.getErrorCode());
    }

    @Test
    public void execute_returnsValidForProperCart() {
        ValidateCheckoutUseCase useCase = new ValidateCheckoutUseCase();
        List<CartEntry> cartEntries = Arrays.asList(
            new CartEntry("rice", "Rice Sack", 10000L, 2, 5)
        );

        CheckoutValidationResult result = useCase.execute(cartEntries);

        assertTrue(result.isValid());
        assertEquals(CheckoutValidationResult.ValidationErrorCode.NONE, result.getErrorCode());
    }
}