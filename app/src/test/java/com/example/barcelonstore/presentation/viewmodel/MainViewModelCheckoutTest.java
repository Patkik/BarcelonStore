package com.example.barcelonstore.presentation.viewmodel;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.arch.core.executor.testing.InstantTaskExecutorRule;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.InventoryItem;
import com.example.barcelonstore.domain.repositories.PosRepository;

import org.junit.Test;
import org.junit.Rule;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class MainViewModelCheckoutTest {

    @Rule
    public InstantTaskExecutorRule instantTaskExecutorRule = new InstantTaskExecutorRule();

    @Test
    public void checkout_ignoresReEntryWhileInFlight() throws Exception {
        CountDownLatch checkoutStarted = new CountDownLatch(1);
        CountDownLatch allowFinish = new CountDownLatch(1);
        BlockingRepository repository = new BlockingRepository(checkoutStarted, allowFinish);
        MainViewModel viewModel = new MainViewModel(new Application(), repository);

        viewModel.addQuantity(new InventoryItem("rice", "Rice Sack", 10, 10000L));

        viewModel.checkout();
        assertTrue(checkoutStarted.await(2, TimeUnit.SECONDS));

        viewModel.checkout();
        assertEquals(1, repository.checkoutCalls.get());

        allowFinish.countDown();
        Thread.sleep(100);
        assertTrue(Boolean.FALSE.equals(viewModel.getCheckoutInFlight().getValue()));
    }

    private static class BlockingRepository implements PosRepository {
        private final MutableLiveData<List<InventoryItem>> inventoryLiveData;
        private final CountDownLatch checkoutStarted;
        private final CountDownLatch allowFinish;
        private final AtomicInteger checkoutCalls = new AtomicInteger(0);

        BlockingRepository(CountDownLatch checkoutStarted, CountDownLatch allowFinish) {
            this.checkoutStarted = checkoutStarted;
            this.allowFinish = allowFinish;
            this.inventoryLiveData = new MutableLiveData<>(Arrays.asList(
                    new InventoryItem("rice", "Rice Sack", 10, 10000L)
            ));
        }

        @Override
        public LiveData<List<InventoryItem>> observeInventory() {
            return inventoryLiveData;
        }

        @Override
        public void seedInventoryIfEmpty() {
        }

        @Override
        public CheckoutResult processCheckout(List<CartEntry> cartEntries, CheckoutSummary summary) {
            checkoutCalls.incrementAndGet();
            checkoutStarted.countDown();
            try {
                allowFinish.await(2, TimeUnit.SECONDS);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
            return CheckoutResult.success();
        }
    }
}