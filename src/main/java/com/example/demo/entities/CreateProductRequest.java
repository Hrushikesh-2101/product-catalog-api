package com.example.demo.entities;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateProductRequest(
    @NotBlank String name,
    @NotBlank String sku,
    String description,
    @NotNull @Positive Double price,
    @NotBlank String category) {}
