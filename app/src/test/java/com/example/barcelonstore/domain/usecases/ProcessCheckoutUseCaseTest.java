package com.example.barcelonstore.domain.usecases;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.InventoryItem;
import com.example.barcelonstore.domain.repositories.PosRepository;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ProcessCheckoutUseCaseTest {

    @Test
    public void execute_returnsValidationFailureAndSkipsRepository() {
        FakePosRepository repository = new FakePosRepository(CheckoutResult.success());
        ProcessCheckoutUseCase useCase = new ProcessCheckoutUseCase(
                repository,
                new ValidateCheckoutUseCase(),
                new CalculateCheckoutTotalUseCase()
        );

        CheckoutResult result = useCase.execute(Arrays.asList(
                new CartEntry("rice", "Rice Sack", 10000L, 3, 1)
        ), 0L);

        assertFalse(result.isSuccess());
        assertEquals(CheckoutResult.FailureCategory.VALIDATION, result.getFailureCategory());
        assertEquals(0, repository.checkoutCallCount);
    }

    @Test
    public void execute_returnsRepositorySuccess() {
        FakePosRepository repository = new FakePosRepository(CheckoutResult.success());
        ProcessCheckoutUseCase useCase = new ProcessCheckoutUseCase(
                repository,
                new ValidateCheckoutUseCase(),
                new CalculateCheckoutTotalUseCase()
        );

        CheckoutResult result = useCase.execute(validCart(), 500L);

        assertTrue(result.isSuccess());
        assertEquals(CheckoutResult.FailureCategory.NONE, result.getFailureCategory());
        assertEquals(1, repository.checkoutCallCount);
    }

    @Test
    public void execute_returnsStorageFailure() {
        FakePosRepository repository = new FakePosRepository(CheckoutResult.storageFailure());
        ProcessCheckoutUseCase useCase = new ProcessCheckoutUseCase(
                repository,
                new ValidateCheckoutUseCase(),
                new CalculateCheckoutTotalUseCase()
        );

        CheckoutResult result = useCase.execute(validCart(), 0L);

        assertFalse(result.isSuccess());
        assertEquals(CheckoutResult.FailureCategory.STORAGE, result.getFailureCategory());
    }

    @Test
    public void execute_returnsUnknownFailure() {
        FakePosRepository repository = new FakePosRepository(CheckoutResult.unknownFailure());
        ProcessCheckoutUseCase useCase = new ProcessCheckoutUseCase(
                repository,
                new ValidateCheckoutUseCase(),
                new CalculateCheckoutTotalUseCase()
        );

        CheckoutResult result = useCase.execute(validCart(), 0L);

        assertFalse(result.isSuccess());
        assertEquals(CheckoutResult.FailureCategory.UNKNOWN, result.getFailureCategory());
    }

    private List<CartEntry> validCart() {
        return Arrays.asList(new CartEntry("rice", "Rice Sack", 10000L, 2, 5));
    }

    private static class FakePosRepository implements PosRepository {
        private final CheckoutResult resultToReturn;
        int checkoutCallCount;

        FakePosRepository(CheckoutResult resultToReturn) {
            this.resultToReturn = resultToReturn;
        }

        @Override
        public LiveData<List<InventoryItem>> observeInventory() {
            return new MutableLiveData<>(Collections.emptyList());
        }

        @Override
        public void seedInventoryIfEmpty() {
        }

        @Override
        public CheckoutResult processCheckout(List<CartEntry> cartEntries, CheckoutSummary summary) {
            checkoutCallCount++;
            return resultToReturn;
        }
    }
}