package com.example.demo.entities;

import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductDto toDto(Product product) {
        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getCategory(),
                product.getPrice(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    public Product toEntity(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setSku(request.sku());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setPrice(request.price());
        return product;
    }

    public Product toEntity(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.name());
        product.setSku(productDto.sku());
        product.setDescription(productDto.description());
        product.setCategory(productDto.category());
        product.setPrice(productDto.price());
        return product;
    }

    public void updateEntityFromDto(ProductDto productDto, Product exitingProduct) {
        exitingProduct.setName(productDto.name());
        exitingProduct.setSku(productDto.sku());
        exitingProduct.setDescription(productDto.description());
        exitingProduct.setCategory(productDto.category());
        exitingProduct.setPrice(productDto.price());
    }
}
