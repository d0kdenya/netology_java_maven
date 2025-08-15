package com.example.product;

import java.util.*;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> data = new LinkedHashMap<>();

    @Override public List<Product> findAll() { return new ArrayList<>(data.values()); }
    @Override public Optional<Product> findById(long id) { return Optional.ofNullable(data.get(id)); }
    @Override public void save(Product p) { data.put(p.getId(), p); }
}