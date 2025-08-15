package com.example.cart;

import com.example.product.Product;

public class CartItem {
    private final Product product;
    private int qty;

    public CartItem(Product product, int qty) {
        if (product == null) throw new IllegalArgumentException("product null");
        if (qty <= 0) throw new IllegalArgumentException("qty <= 0");
        this.product = product;
        this.qty = qty;
    }
    public Product getProduct() { return product; }
    public int getQty() { return qty; }
    public void inc(int d) { if (d <= 0) throw new IllegalArgumentException(); this.qty += d; }
    public int getTotalCents() { return product.getPriceCents() * qty; }
}

