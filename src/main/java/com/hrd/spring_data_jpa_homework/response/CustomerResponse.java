package com.hrd.spring_data_jpa_homework.response;

import com.hrd.spring_data_jpa_homework.entity.Customer;
import com.hrd.spring_data_jpa_homework.entity.CustomerAccount;

public record CustomerResponse(
        Long customerId,
        String name,
        String address,
        String phoneNumber,
        String username,
        String password,
        Boolean isActive
) {
    public static CustomerResponse toCustomerResponse(Customer customer, CustomerAccount account) {
        return new CustomerResponse(customer.getCustomerId(), customer.getName(), customer.getAddress(), customer.getPhoneNumber(), account.getUsername(), account.getPassword(),  account.getIsActive());
    }

    public static CustomerResponse toCustomerResponse(Customer customer) {
        CustomerAccount account = customer.getCustomerAccount();
        return new CustomerResponse(customer.getCustomerId(), customer.getName(), customer.getAddress(), customer.getPhoneNumber(), account.getUsername(), account.getPassword(),  account.getIsActive());
    }
}
