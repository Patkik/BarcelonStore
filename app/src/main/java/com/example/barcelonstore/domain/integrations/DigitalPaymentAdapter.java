package com.example.barcelonstore.domain.integrations;

public interface DigitalPaymentAdapter {
    String requestPayment(double amount);
}