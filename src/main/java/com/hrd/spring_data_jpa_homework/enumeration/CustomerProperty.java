package com.hrd.spring_data_jpa_homework.enumeration;

import lombok.Getter;

@Getter
public enum CustomerProperty {
    ID("customerId"), NAME("name");

    private final String value;
    CustomerProperty(String value) {
        this.value = value;
    }
}
