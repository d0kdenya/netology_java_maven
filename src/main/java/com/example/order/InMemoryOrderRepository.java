package com.example.order;

import java.util.*;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Long, Order> data = new LinkedHashMap<>();

    @Override public void save(Order order) { data.put(order.getId(), order); }
    @Override public Optional<Order> findById(long id) { return Optional.ofNullable(data.get(id)); }
    @Override public List<Order> findAll() { return new ArrayList<>(data.values()); }
}

