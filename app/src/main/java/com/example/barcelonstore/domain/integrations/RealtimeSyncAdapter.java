package com.example.barcelonstore.domain.integrations;

import com.example.barcelonstore.domain.models.SaleTransaction;

public interface RealtimeSyncAdapter {
    void publishSale(SaleTransaction saleTransaction);
}