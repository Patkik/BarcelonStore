package com.example.barcelonstore.domain.repositories;

import androidx.lifecycle.LiveData;

import com.example.barcelonstore.domain.models.CartEntry;
import com.example.barcelonstore.domain.models.CheckoutResult;
import com.example.barcelonstore.domain.models.CheckoutSummary;
import com.example.barcelonstore.domain.models.InventoryItem;

import java.util.List;

public interface PosRepository {
    LiveData<List<InventoryItem>> observeInventory();

    void seedInventoryIfEmpty();

    CheckoutResult processCheckout(List<CartEntry> cartEntries, CheckoutSummary summary);
}