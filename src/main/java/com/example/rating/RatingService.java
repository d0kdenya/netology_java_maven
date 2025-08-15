package com.example.rating;

import com.example.product.Product;
import com.example.product.ProductRepository;

public class RatingService {
    private final ProductRepository repo;

    public RatingService(ProductRepository repo) {
        this.repo = repo;
    }

    public void rate(Product p, int stars) {
        p.applyRating(stars);
        repo.save(p);
    }
}

