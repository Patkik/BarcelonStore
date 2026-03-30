package com.example.barcelonstore.domain.models;

import java.util.List;

public class SaleTransaction {
    private String id;
    private List<SackItem> items;
    private double totalPrice;
    private double discountOrBargain;
    private String paymentMethod; // e.g., "Cash", "GCash", "Maya"
    private long timestamp;

    public SaleTransaction() {
    }

    public SaleTransaction(String id, List<SackItem> items, double totalPrice, double discountOrBargain, String paymentMethod, long timestamp) {
        this.id = id;
        this.items = items;
        this.totalPrice = totalPrice;
        this.discountOrBargain = discountOrBargain;
        this.paymentMethod = paymentMethod;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<SackItem> getItems() { return items; }
    public void setItems(List<SackItem> items) { this.items = items; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public double getDiscountOrBargain() { return discountOrBargain; }
    public void setDiscountOrBargain(double discountOrBargain) { this.discountOrBargain = discountOrBargain; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
