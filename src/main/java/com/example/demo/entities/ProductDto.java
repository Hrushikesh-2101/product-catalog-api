package com.example.demo.entities;

import java.time.Instant;

public record ProductDto(
        Long id,
        String name,
        String sku,
        String description,
        String category,
        Double price,
        Instant createdAt,
        Instant updatedAt
) {}
