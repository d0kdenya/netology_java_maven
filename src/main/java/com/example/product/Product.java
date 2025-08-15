package com.example.product;

import com.example.category.Category;

import java.util.Objects;

public class Product {
    private final long id;
    private final String name;
    private final String brand;
    private final Category category;
    private final int priceCents;
    private double ratingAvg;
    private int ratingCount;

    public Product(long id, String name, String brand, Category category, int priceCents) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is blank");
        if (brand == null || brand.isBlank()) throw new IllegalArgumentException("brand is blank");
        if (category == null) throw new IllegalArgumentException("category is null");
        if (priceCents < 0) throw new IllegalArgumentException("price < 0");
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.priceCents = priceCents;
        this.ratingAvg = 0.0;
        this.ratingCount = 0;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public Category getCategory() { return category; }
    public int getPriceCents() { return priceCents; }
    public double getRatingAvg() { return ratingAvg; }
    public int getRatingCount() { return ratingCount; }

    public void applyRating(int stars) {
        if (stars < 1 || stars > 5) throw new IllegalArgumentException("rating 1..5");
        double total = ratingAvg * ratingCount + stars;
        ratingCount += 1;
        ratingAvg = total / ratingCount;
    }

    @Override public String toString() {
        return "#" + id + " " + name + " [" + brand + "] " + category +
                " — " + (priceCents / 100) + "." + String.format("%02d", priceCents % 100) + "₽" +
                " ★" + String.format("%.2f", ratingAvg) + " (" + ratingCount + ")";
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        return id == ((Product) o).id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
}

