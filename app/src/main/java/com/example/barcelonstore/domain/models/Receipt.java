package com.example.barcelonstore.domain.models;

public class Receipt {
    private String id;
    private String transactionId;
    private String qrCodeData;
    private long timestamp;

    public Receipt() {
    }

    public Receipt(String id, String transactionId, String qrCodeData, long timestamp) {
        this.id = id;
        this.transactionId = transactionId;
        this.qrCodeData = qrCodeData;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getQrCodeData() { return qrCodeData; }
    public void setQrCodeData(String qrCodeData) { this.qrCodeData = qrCodeData; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
