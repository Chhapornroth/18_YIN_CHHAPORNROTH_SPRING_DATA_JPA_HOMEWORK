package com.hrd.spring_data_jpa_homework.response;

import com.hrd.spring_data_jpa_homework.entity.Product;

import java.math.BigDecimal;

public record ProductResponse(
        Long productId,
        String name,
        BigDecimal unitPrice,
        String description
) {
    public static ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getProductId(), product.getName(), product.getUnitPrice(), product.getDescription());
    }
}