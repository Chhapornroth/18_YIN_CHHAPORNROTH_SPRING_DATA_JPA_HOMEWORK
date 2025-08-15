package com.hrd.spring_data_jpa_homework.request;

import com.hrd.spring_data_jpa_homework.entity.Product;

import java.math.BigDecimal;

public record ProductRequest (
    String name,
    BigDecimal unitPrice,
    String description
){
    public Product toEntity() {
        return new Product(null, this.name, this.unitPrice, this.description);
    }
}
