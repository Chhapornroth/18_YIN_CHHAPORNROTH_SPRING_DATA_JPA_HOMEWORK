package com.hrd.spring_data_jpa_homework.controller;

import com.hrd.spring_data_jpa_homework.base.BaseController;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.base.ResponseAPI;
import com.hrd.spring_data_jpa_homework.enumeration.OrderProperty;
import com.hrd.spring_data_jpa_homework.request.OrderRequest;
import com.hrd.spring_data_jpa_homework.response.OrderResponse;
import com.hrd.spring_data_jpa_homework.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController extends BaseController {
    private final OrderService orderService;

    @PostMapping("/customers/{customer-id}")
    @Operation(summary = "Create order(s) for a customer", description = "Creates one new order for the given customer using a non-empty list of `OrderRequest` items (each item represents an order line). Returns the created order with calculated totals.")
    public ResponseEntity<ResponseAPI<OrderResponse>> addOrder(@PathVariable("customer-id") Long customerId, @RequestBody List<@Valid OrderRequest> requests) {
        return response("Order has been created successfully.", orderService.addOrder(customerId, requests), HttpStatus.CREATED);
    }

    @GetMapping("/{order-id}")
    @Operation(summary = "Get order details by ID", description = "Fetches a single order, including its line items and status, using the provided order ID.")
    public ResponseEntity<ResponseAPI<OrderResponse>> getOrderById(@PathVariable("order-id") Long id) {
        return response("Order details retrieved successfully.", orderService.getOrderById(id));
    }

    @GetMapping("/customers/{customer-id}")
    @Operation(summary = "List orders by customer (paginated)", description = "Retrieves a paginated list of orders for the specified customer. Supports page/size and sorting by `OrderProperty` with `Sort.Direction`.")
    public ResponseEntity<ResponseAPI<PaginationResponseAPI<OrderResponse>>> getAllOrders(
            @RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam OrderProperty OrderProperty,
            @RequestParam Sort.Direction direction,
            @PathVariable("customer-id") Long customerId) {
        return response("Order list by customer retrieved successfully.", orderService.getAllOrders(page, size, OrderProperty, direction, customerId));
    }

    @PutMapping("/{Order-id}")
    @Operation(summary = "Update existing Order", description = "Updates the details of an existing Order based on the provided Order ID and request body.")
    public ResponseEntity<ResponseAPI<OrderResponse>> updateOrderById(@PathVariable("Order-id") Long id, @RequestBody @Valid OrderRequest request) {
        return response("Order has been updated successfully.", orderService.updateOrderById(id, request));
    }

    @DeleteMapping("/{order-id}")
    @Operation(summary = "Delete order by ID", description = "Deletes an order from the system using the specified order ID.")
    public ResponseEntity<ResponseAPI<Object>> deleteOrderById(@PathVariable("order-id") Long id) {
        orderService.deleteOrderById(id);
        return response("Order has been deleted successfully.", HttpStatus.OK);
    }
}