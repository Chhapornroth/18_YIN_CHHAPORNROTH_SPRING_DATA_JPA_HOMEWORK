package com.hrd.spring_data_jpa_homework.request;

import com.hrd.spring_data_jpa_homework.entity.Customer;
import com.hrd.spring_data_jpa_homework.entity.Order;
import com.hrd.spring_data_jpa_homework.enumeration.OrderStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderRequest(
        @NotNull(message = "quantity must be not null")
        @Min(value = 1, message = "quantity has a minimum value of 1")
        Integer quantity,

        @NotNull(message = "product id must be not null")
        @Positive(message = "product id must be positive")
        Long productId
) {
        public static Order toEntity(BigDecimal totalAmount, Customer customer){ return new Order(null, Instant.now(), totalAmount, OrderStatus.PENDING, customer); }
}
