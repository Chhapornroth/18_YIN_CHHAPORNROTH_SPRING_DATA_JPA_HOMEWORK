package com.hrd.spring_data_jpa_homework.enumeration;

import lombok.Getter;

@Getter
public enum OrderProperty {
    ID("orderId"), ORDER_DATE("orderDate"), TOTAL_AMOUNT("totalAmount");

    private final String value;
    OrderProperty(String value) {
        this.value = value;
    }
}
