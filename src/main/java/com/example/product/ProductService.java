package com.example.product;

import com.example.category.Category;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public List<Product> listAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(Product::getCategory).thenComparing(Product::getName))
                .collect(Collectors.toList());
    }

    public List<Product> search(String keyword, Integer minPriceCents, Integer maxPriceCents, String brand, Category category) {
        String kw = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT);
        return repo.findAll().stream()
                .filter(p -> kw.isEmpty() || p.getName().toLowerCase(Locale.ROOT).contains(kw))
                .filter(p -> brand == null || p.getBrand().equalsIgnoreCase(brand))
                .filter(p -> category == null || p.getCategory() == category)
                .filter(p -> minPriceCents == null || p.getPriceCents() >= minPriceCents)
                .filter(p -> maxPriceCents == null || p.getPriceCents() <= maxPriceCents)
                .sorted(Comparator.comparing(Product::getPriceCents))
                .collect(Collectors.toList());
    }

    public Product getOrThrow(long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Товар не найден: " + id));
    }
}

