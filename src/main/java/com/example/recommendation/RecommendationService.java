package com.example.recommendation;

import com.example.category.Category;
import com.example.product.Product;
import com.example.product.ProductRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RecommendationService {
    private static final int LIMIT = 5;
    private final ProductRepository repo;

    public RecommendationService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> topInCategory(Category c) {
        return repo.findAll().stream()
                .filter(p -> p.getCategory() == c)
                .sorted(Comparator.comparing(Product::getRatingAvg).reversed()
                        .thenComparing(Product::getPriceCents))
                .limit(LIMIT)
                .collect(Collectors.toList());
    }
}