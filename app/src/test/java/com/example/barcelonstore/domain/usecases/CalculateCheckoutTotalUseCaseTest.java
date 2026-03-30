package com.example.barcelonstore.domain.usecases;

import static org.junit.Assert.assertEquals;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutSummary;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class CalculateCheckoutTotalUseCaseTest {

    @Test
    public void execute_appliesDiscountAndReturnsExpectedTotal() {
        CalculateCheckoutTotalUseCase useCase = new CalculateCheckoutTotalUseCase();
        List<CartEntry> cartEntries = Arrays.asList(
            new CartEntry("rice", "Rice Sack", 10000L, 2, 10),
            new CartEntry("corn", "Corn Sack", 5000L, 1, 10)
        );

        CheckoutSummary summary = useCase.execute(cartEntries, 2000L);

        assertEquals(25000L, summary.getSubtotalMinor());
        assertEquals(2000L, summary.getBargainDiscountMinor());
        assertEquals(23000L, summary.getTotalMinor());
        assertEquals(3, summary.getTotalItems());
    }

    @Test
    public void execute_clampsDiscountToSubtotalAndNotNegative() {
        CalculateCheckoutTotalUseCase useCase = new CalculateCheckoutTotalUseCase();
        List<CartEntry> cartEntries = Arrays.asList(
            new CartEntry("rice", "Rice Sack", 12000L, 1, 10)
        );

        CheckoutSummary overDiscountSummary = useCase.execute(cartEntries, 50000L);
        CheckoutSummary negativeDiscountSummary = useCase.execute(cartEntries, -2500L);

        assertEquals(12000L, overDiscountSummary.getBargainDiscountMinor());
        assertEquals(0L, overDiscountSummary.getTotalMinor());
        assertEquals(0L, negativeDiscountSummary.getBargainDiscountMinor());
        assertEquals(12000L, negativeDiscountSummary.getTotalMinor());
    }
}