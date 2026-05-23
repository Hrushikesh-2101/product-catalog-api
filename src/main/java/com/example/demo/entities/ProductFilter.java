package com.example.demo.entities;

public record ProductFilter(
        String q,
        String category,
        Double minPrice,
        Double maxPrice) {}
