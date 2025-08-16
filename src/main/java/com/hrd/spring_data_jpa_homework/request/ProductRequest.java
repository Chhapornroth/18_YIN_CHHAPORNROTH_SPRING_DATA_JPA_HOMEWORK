package com.hrd.spring_data_jpa_homework.request;

import com.hrd.spring_data_jpa_homework.entity.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequest (
    @NotBlank
    String name,

    @Min(0)
    @NotNull
    BigDecimal unitPrice,

    String description
){
    public Product toEntity() {
        return new Product(null, this.name(), this.unitPrice(), this.description());
    }
    public Product toEntity(Long id) { return new Product(id, this.name(), this.unitPrice(), this.description()); }
}
