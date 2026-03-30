package com.example.barcelonstore.presentation.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.InventoryItem;
import com.example.barcelonstore.domain.repositories.PosRepository;
import com.example.barcelonstore.domain.usecases.CalculateCheckoutTotalUseCase;
import com.example.barcelonstore.domain.usecases.ProcessCheckoutUseCase;
import com.example.barcelonstore.domain.usecases.ValidateCheckoutUseCase;
import com.example.barcelonstore.presentation.util.MoneyFormatters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainViewModel extends AndroidViewModel {
    private final PosRepository repository;
    private final CalculateCheckoutTotalUseCase calculateCheckoutTotalUseCase;
    private final ProcessCheckoutUseCase processCheckoutUseCase;
    private final ExecutorService ioExecutor;

    private final LiveData<List<InventoryItem>> inventory;
    private final MutableLiveData<Map<String, Integer>> cartQuantities;
    private final MutableLiveData<Long> bargainDiscountMinor;
    private final MediatorLiveData<CheckoutSummary> checkoutSummary;
    private final MutableLiveData<CheckoutResult> checkoutResult;
    private final MutableLiveData<Boolean> checkoutInFlight;

    public MainViewModel(@NonNull Application application, PosRepository repository) {
        super(application);
        this.repository = repository;
        this.calculateCheckoutTotalUseCase = new CalculateCheckoutTotalUseCase();
        this.processCheckoutUseCase = new ProcessCheckoutUseCase(
                repository,
                new ValidateCheckoutUseCase(),
                calculateCheckoutTotalUseCase
        );
        this.ioExecutor = Executors.newSingleThreadExecutor();

        this.inventory = repository.observeInventory();
        this.cartQuantities = new MutableLiveData<>(new HashMap<>());
        this.bargainDiscountMinor = new MutableLiveData<>(0L);
        this.checkoutSummary = new MediatorLiveData<>();
        this.checkoutResult = new MutableLiveData<>();
        this.checkoutInFlight = new MutableLiveData<>(false);

        checkoutSummary.addSource(inventory, ignored -> recalculateSummary());
        checkoutSummary.addSource(cartQuantities, ignored -> recalculateSummary());
        checkoutSummary.addSource(bargainDiscountMinor, ignored -> recalculateSummary());

        repository.seedInventoryIfEmpty();
        recalculateSummary();
    }

    public LiveData<List<InventoryItem>> getInventory() {
        return inventory;
    }

    public LiveData<Map<String, Integer>> getCartQuantities() {
        return cartQuantities;
    }

    public LiveData<CheckoutSummary> getCheckoutSummary() {
        return checkoutSummary;
    }

    public LiveData<CheckoutResult> getCheckoutResult() {
        return checkoutResult;
    }

    public LiveData<Boolean> getCheckoutInFlight() {
        return checkoutInFlight;
    }

    public void onBargainChanged(String bargainInput) {
        long bargainMinor = MoneyFormatters.parseMinorUnits(bargainInput, Locale.getDefault());
        bargainDiscountMinor.setValue(Math.max(0L, bargainMinor));
    }

    public void addQuantity(InventoryItem item) {
        if (item == null) {
            return;
        }
        Map<String, Integer> current = cartQuantities.getValue();
        Map<String, Integer> updated = current == null ? new HashMap<>() : new HashMap<>(current);
        int quantity = updated.getOrDefault(item.getId(), 0);
        if (quantity < item.getStockCount()) {
            updated.put(item.getId(), quantity + 1);
        }
        cartQuantities.setValue(updated);
    }

    public void removeQuantity(InventoryItem item) {
        if (item == null) {
            return;
        }
        Map<String, Integer> current = cartQuantities.getValue();
        Map<String, Integer> updated = current == null ? new HashMap<>() : new HashMap<>(current);
        int quantity = updated.getOrDefault(item.getId(), 0);
        if (quantity <= 1) {
            updated.remove(item.getId());
        } else {
            updated.put(item.getId(), quantity - 1);
        }
        cartQuantities.setValue(updated);
    }

    public void checkout() {
        if (Boolean.TRUE.equals(checkoutInFlight.getValue())) {
            return;
        }

        checkoutInFlight.setValue(true);
        List<CartEntry> cartEntries = buildCartEntries();
        long bargainMinor = bargainDiscountMinor.getValue() == null ? 0L : bargainDiscountMinor.getValue();
        ioExecutor.execute(() -> {
            try {
                CheckoutResult result = processCheckoutUseCase.execute(cartEntries, bargainMinor);
                checkoutResult.postValue(result);
                if (result.isSuccess()) {
                    cartQuantities.postValue(new HashMap<>());
                    bargainDiscountMinor.postValue(0L);
                }
            } finally {
                checkoutInFlight.postValue(false);
            }
        });
    }

    private void recalculateSummary() {
        checkoutSummary.setValue(calculateCheckoutTotalUseCase.execute(
                buildCartEntries(),
            bargainDiscountMinor.getValue() == null ? 0L : bargainDiscountMinor.getValue()
        ));
    }

    private List<CartEntry> buildCartEntries() {
        List<CartEntry> cartEntries = new ArrayList<>();
        List<InventoryItem> inventoryItems = inventory.getValue();
        Map<String, Integer> quantities = cartQuantities.getValue();

        if (inventoryItems == null || quantities == null) {
            return cartEntries;
        }

        for (InventoryItem item : inventoryItems) {
            int quantity = quantities.getOrDefault(item.getId(), 0);
            if (quantity > 0) {
                cartEntries.add(new CartEntry(
                        item.getId(),
                        item.getName(),
                        item.getUnitPriceMinor(),
                        quantity,
                        item.getStockCount()
                ));
            }
        }
        return cartEntries;
    }

    @Override
    protected void onCleared() {
        ioExecutor.shutdownNow();
        super.onCleared();
    }
}