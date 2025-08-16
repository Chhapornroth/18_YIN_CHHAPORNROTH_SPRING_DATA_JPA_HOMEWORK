package com.hrd.spring_data_jpa_homework.service;

import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.enumeration.OrderProperty;
import com.hrd.spring_data_jpa_homework.request.OrderRequest;
import com.hrd.spring_data_jpa_homework.response.OrderResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface OrderService {
    OrderResponse addOrder(Long customerId, List<@Valid OrderRequest> requests);

    OrderResponse getOrderById(Long id);

    PaginationResponseAPI<OrderResponse> getAllOrders(Integer page, Integer size, OrderProperty orderProperty, Sort.Direction direction, Long customerId);

    OrderResponse updateOrderById(Long id, @Valid OrderRequest request);

    void deleteOrderById(Long id);
}
