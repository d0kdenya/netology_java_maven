package com.example.checkout;

import com.example.cart.Cart;
import com.example.delivery.DeliveryService;
import com.example.generator.IdGenerator;
import com.example.logger.Logger;
import com.example.order.Order;
import com.example.order.OrderRepository;
import com.example.order.OrderStatus;
import com.example.payment.PaymentProcessor;

public class CheckoutService {
    private static final double RETURN_FEE_RATE = 0.0;
    private final PaymentProcessor payment;
    private final DeliveryService delivery;
    private final OrderRepository orders;
    private final Logger logger = Logger.getInstance();

    public CheckoutService(PaymentProcessor payment, DeliveryService delivery, OrderRepository orders) {
        this.payment = payment;
        this.delivery = delivery;
        this.orders = orders;
    }

    public Order checkout(Cart cart) {
        if (cart.isEmpty()) throw new IllegalStateException("Корзина пуста");
        int total = cart.totalCents();
        logger.log("Сумма к оплате: " + money(total));
        if (!payment.charge(total)) throw new IllegalStateException("Оплата не прошла");
        long orderId = IdGenerator.nextId();
        Order order = new Order(orderId, cart.getItems(), total, "PENDING");
        order.setStatus(OrderStatus.PAID);
        String track = delivery.createShipment(order);
        order = new Order(orderId, order.getItems(), total, track);
        order.setStatus(OrderStatus.SHIPPED);
        orders.save(order);
        logger.log("Заказ оформлен: " + order);
        cart.clear();
        return order;
    }

    public void markDelivered(long orderId) {
        Order order = orders.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Заказ не найден"));
        order.setStatus(OrderStatus.DELIVERED);
        orders.save(order);
        logger.log("Заказ доставлен: " + order);
    }

    public Order repeat(long orderId) {
        Order prev = orders.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Заказ не найден"));
        Order copy = new Order(IdGenerator.nextId(), prev.getItems(), prev.getTotalCents(), "PENDING");
        orders.save(copy);
        logger.log("Создан повтор заказа: " + copy);
        return copy;
    }

    public void returnOrder(long orderId) {
        Order order = orders.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Заказ не найден"));
        if (order.getStatus() != OrderStatus.DELIVERED) throw new IllegalStateException("Можно вернуть только доставленные заказы");
        order.setStatus(OrderStatus.RETURNED);
        orders.save(order);
        int fee = (int)Math.round(order.getTotalCents() * RETURN_FEE_RATE);
        logger.log("Возврат обработан, удержание: " + money(fee));
    }

    public String track(String trackingCode) {
        return delivery.track(trackingCode);
    }

    private static String money(int cents) {
        return (cents / 100) + "." + String.format("%02d", cents % 100) + "₽";
    }
}

