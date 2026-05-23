package com.example.demo.repositories;

import com.example.demo.entities.Product;
import com.example.demo.entities.ProductFilter;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class ProductSpecifications {

    private ProductSpecifications() {}

    public static Specification<Product> withFilter(ProductFilter filter) {
        return Specification.allOf(
                searchText(filter.q()),
                hasCategory(filter.category()),
                minPrice(filter.minPrice()),
                maxPrice(filter.maxPrice()));
    }

    private static Specification<Product> searchText(String q) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(q)) {
                return cb.conjunction();
            }
            String pattern = "%" + q.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("sku")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern));
        };
    }

    private static Specification<Product> hasCategory(String category) {
        return (root, query, cb) ->
                StringUtils.hasText(category)
                        ? cb.equal(root.get("category"), category)
                        : cb.conjunction();
    }

    private static Specification<Product> minPrice(Double minPrice) {
        return (root, query, cb) ->
                minPrice != null
                        ? cb.greaterThanOrEqualTo(root.get("price"), minPrice)
                        : cb.conjunction();
    }

    private static Specification<Product> maxPrice(Double maxPrice) {
        return (root, query, cb) ->
                maxPrice != null
                        ? cb.lessThanOrEqualTo(root.get("price"), maxPrice)
                        : cb.conjunction();
    }
}
