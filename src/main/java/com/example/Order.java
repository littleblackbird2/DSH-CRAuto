package com.example;

import java.time.Instant;

/** 一条订单。金额单位是元。 */
public final class Order {
    private final String id;
    private final String customer;
    private final double unitPrice;
    private final int quantity;
    private final Instant createdAt;
    private OrderStatus status;

    public Order(String id, String customer, double unitPrice, int quantity) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (unitPrice < 0 || quantity <= 0) {
            throw new IllegalArgumentException("unitPrice/quantity out of range");
        }
        this.id = id;
        this.customer = customer;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.createdAt = Instant.now();
        this.status = OrderStatus.NEW;
    }

    public String getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double total() {
        return unitPrice * quantity;
    }
}
