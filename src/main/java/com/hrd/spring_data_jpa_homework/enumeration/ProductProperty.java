package com.hrd.spring_data_jpa_homework.enumeration;

import lombok.Getter;

@Getter
public enum ProductProperty {
    ID("productId"), NAME("name"), UNIT_PRICE("unitPrice");

    private final String value;

    ProductProperty(String value) {
        this.value = value;
    }

}
