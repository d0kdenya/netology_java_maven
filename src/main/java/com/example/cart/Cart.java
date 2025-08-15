package com.example.cart;

import com.example.product.Product;

import java.util.*;

public class Cart {
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public void add(Product p, int qty) {
        CartItem ex = items.get(p.getId());
        if (ex == null) items.put(p.getId(), new CartItem(p, qty));
        else ex.inc(qty);
    }

    public boolean remove(long productId) {
        return items.remove(productId) != null;
    }

    public void clear() { items.clear(); }

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public int totalCents() {
        return items.values().stream().mapToInt(CartItem::getTotalCents).sum();
    }

    public boolean isEmpty() { return items.isEmpty(); }
}

