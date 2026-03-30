package com.example.barcelonstore.data.integrations;

import com.example.barcelonstore.domain.integrations.DigitalPaymentAdapter;

public class NoOpDigitalPaymentAdapter implements DigitalPaymentAdapter {
    @Override
    public String requestPayment(double amount) {
        return "OFFLINE_ONLY";
    }
}