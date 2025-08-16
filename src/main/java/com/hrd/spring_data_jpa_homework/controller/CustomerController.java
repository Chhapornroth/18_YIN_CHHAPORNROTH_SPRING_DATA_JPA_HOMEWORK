package com.hrd.spring_data_jpa_homework.controller;

import com.hrd.spring_data_jpa_homework.base.BaseController;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.base.ResponseAPI;
import com.hrd.spring_data_jpa_homework.enumeration.CustomerProperty;
import com.hrd.spring_data_jpa_homework.request.CustomerRequest;
import com.hrd.spring_data_jpa_homework.response.CustomerResponse;
import com.hrd.spring_data_jpa_homework.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
public class CustomerController extends BaseController {
    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create a new customer", description = "Accepts a valid `CustomerRequest` object to create a new customer record. Returns the newly created customer's details.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> addCustomer(@RequestBody @Valid CustomerRequest request) {
        return response("Customer has been created successfully.", customerService.addCustomer(request), HttpStatus.CREATED);
    }

    @GetMapping("/{customer-id}")
    @Operation(summary = "Get customer by ID", description = "Fetches detailed information about a single customer using the provided customer ID.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> getCustomerById(@PathVariable("customer-id") Long id) {
        return response("Customer details retrieved successfully.", customerService.getCustomerById(id));
    }

    @GetMapping
    @Operation(summary = "Get paginated list of customers", description = "Retrieves all customers in a paginated format. You can specify the page number, page size, sorting property, and sort direction.")
    public ResponseEntity<ResponseAPI<PaginationResponseAPI<CustomerResponse>>> getAllCustomers(
            @RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam CustomerProperty customerProperty,
            @RequestParam Sort.Direction direction
    ) {
        return response("Customer list retrieved successfully.", customerService.getAllCustomers(page, size, customerProperty, direction));
    }

    @PutMapping("/{customer-id}")
    @Operation(summary = "Update existing customer", description = "Updates the details of an existing customer based on the provided customer ID and request body.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> updateCustomerById(@PathVariable("customer-id") Long id, @RequestBody @Valid CustomerRequest request) {
        return response("Customer has been updated successfully.", customerService.updateCustomerById(id, request));
    }

    @DeleteMapping("/{customer-id}")
    @Operation(summary = "Delete customer by ID", description = "Removes a customer record from the system based on the provided customer ID.")
    public ResponseEntity<ResponseAPI<Object>> deleteCustomerById(@PathVariable("customer-id") Long id) {
        customerService.deleteCustomerById(id);
        return response("Customer has been deleted successfully.", HttpStatus.OK);
    }
}