package com.hrd.spring_data_jpa_homework.service;

import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.enumeration.CustomerProperty;
import com.hrd.spring_data_jpa_homework.request.CustomerRequest;
import com.hrd.spring_data_jpa_homework.response.CustomerResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;

public interface CustomerService {
    CustomerResponse addCustomer(@Valid CustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    PaginationResponseAPI<CustomerResponse> getAllCustomers(Integer page, Integer size, CustomerProperty customerProperty, Sort.Direction direction);

    CustomerResponse updateCustomerById(Long id, @Valid CustomerRequest request);

    void deleteCustomerById(Long id);
}
