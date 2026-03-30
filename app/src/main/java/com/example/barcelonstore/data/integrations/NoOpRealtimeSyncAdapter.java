package com.example.barcelonstore.data.integrations;

import com.example.barcelonstore.domain.integrations.RealtimeSyncAdapter;
import com.example.barcelonstore.domain.models.SaleTransaction;

public class NoOpRealtimeSyncAdapter implements RealtimeSyncAdapter {
    @Override
    public void publishSale(SaleTransaction saleTransaction) {
        // Deferred: integrate Firebase/Pusher implementation.
    }
}