package com.example.cart;

import com.example.logger.Logger;
import com.example.product.Product;

public class CartService {
    private final Cart cart;
    private final Logger logger = Logger.getInstance();

    public CartService(Cart cart) {
        this.cart = cart;
    }

    public void add(Product p, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty <= 0");
        cart.add(p, qty);
        logger.log("Добавлено в корзину: " + p.getName() + " x" + qty);
    }

    public void remove(long productId) {
        if (cart.remove(productId)) logger.log("Удалено из корзины: #" + productId);
        else logger.log("Удаление: товар #" + productId + " отсутствует в корзине");
    }

    public int totalCents() { return cart.totalCents(); }
    public Cart getCart() { return cart; }
}

