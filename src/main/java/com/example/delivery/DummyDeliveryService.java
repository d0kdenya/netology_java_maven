package com.example.delivery;

import com.example.order.Order;

public class DummyDeliveryService implements DeliveryService {
    @Override public String createShipment(Order order) {
        return "TRK-" + order.getId();
    }
    @Override public String track(String trackingCode) {
        return "Статус по " + trackingCode + ": посылка в пути";
    }
}

