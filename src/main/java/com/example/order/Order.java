package com.example.order;

import com.example.cart.CartItem;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final long id;
    private final List<CartItem> items;
    private final int totalCents;
    private OrderStatus status;
    private final String trackingCode;

    public Order(long id, List<CartItem> items, int totalCents, String trackingCode) {
        this.id = id;
        this.items = new ArrayList<>(items);
        this.totalCents = totalCents;
        this.status = OrderStatus.CREATED;
        this.trackingCode = trackingCode;
    }

    public long getId() { return id; }
    public List<CartItem> getItems() { return new ArrayList<>(items); }
    public int getTotalCents() { return totalCents; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getTrackingCode() { return trackingCode; }

    @Override public String toString() {
        return "Order#" + id + " total=" + (totalCents / 100) + "." + String.format("%02d", totalCents % 100) +
                "₽ status=" + status + " track=" + trackingCode;
    }
}

