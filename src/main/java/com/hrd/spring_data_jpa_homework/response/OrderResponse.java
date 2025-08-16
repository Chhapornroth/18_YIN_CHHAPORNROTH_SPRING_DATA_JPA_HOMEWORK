package com.hrd.spring_data_jpa_homework.response;

import com.hrd.spring_data_jpa_homework.enumeration.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(
        Long orderId,
        Instant orderDate,
        BigDecimal totalAmount,
        OrderStatus status,
        CustomerResponse customer,
        List<ProductResponse> products
) {
}
