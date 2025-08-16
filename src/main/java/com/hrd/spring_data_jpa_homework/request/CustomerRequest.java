package com.hrd.spring_data_jpa_homework.request;

import com.hrd.spring_data_jpa_homework.entity.Customer;
import com.hrd.spring_data_jpa_homework.entity.CustomerAccount;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CustomerRequest(
        @NotBlank
        String name,

        @NotBlank
        String address,

        @NotBlank
        @Pattern(regexp = "^0[1-9]\\d{7,8}$", message = "Invalid phone number format")
        String phoneNumber,

        @NotBlank
        String username,

        @NotBlank
        String password
) {
        public Customer toCustomerEntity() { return new Customer(null, this.name(), this.address(), this.phoneNumber(), null, null); }
        public CustomerAccount toCustomerAccountEntity(Customer customer) { return new CustomerAccount(null, customer, this.username(), this.password(), true); }
}
