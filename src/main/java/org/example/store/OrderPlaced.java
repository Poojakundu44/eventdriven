package org.example.store;

import javax.sql.rowset.spi.SyncResolver;

public class OrderPlaced {
    private String orderId;
    private String userId;
    private double amount;
    private String eventId;

    public OrderPlaced() {
    }

    public OrderPlaced(String orderId, String userId, double amount, String eventId) {
        this.orderId = orderId;
        this.userId = userId;
        this.amount = amount;
        this.eventId = eventId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }
}
