package com.example.delivery;

import com.example.order.Order;

public interface DeliveryService {
    String createShipment(Order order);
    String track(String trackingCode);
}
