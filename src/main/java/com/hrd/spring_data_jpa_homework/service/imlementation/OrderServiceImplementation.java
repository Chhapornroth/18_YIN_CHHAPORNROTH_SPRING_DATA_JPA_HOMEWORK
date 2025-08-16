package com.hrd.spring_data_jpa_homework.service.imlementation;

import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Customer;
import com.hrd.spring_data_jpa_homework.entity.Order;
import com.hrd.spring_data_jpa_homework.entity.OrderItem;
import com.hrd.spring_data_jpa_homework.entity.Product;
import com.hrd.spring_data_jpa_homework.enumeration.OrderProperty;
import com.hrd.spring_data_jpa_homework.exception.NotFoundException;
import com.hrd.spring_data_jpa_homework.repository.CustomerRepository;
import com.hrd.spring_data_jpa_homework.repository.OrderItemRepository;
import com.hrd.spring_data_jpa_homework.repository.OrderRepository;
import com.hrd.spring_data_jpa_homework.repository.ProductRepository;
import com.hrd.spring_data_jpa_homework.request.OrderRequest;
import com.hrd.spring_data_jpa_homework.response.CustomerResponse;
import com.hrd.spring_data_jpa_homework.response.OrderResponse;
import com.hrd.spring_data_jpa_homework.response.ProductResponse;
import com.hrd.spring_data_jpa_homework.service.OrderService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImplementation implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderResponse addOrder(Long customerId, List<@Valid OrderRequest> requests) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer with id " + customerId + " not found"));

        AtomicReference<BigDecimal> totalAmount = new AtomicReference<>(BigDecimal.ZERO);
        Set<Long> ids = requests.stream()
                .map(OrderRequest::productId)
                .filter(id -> {
                    Optional<Product> product= productRepository.findById(id);
                    if(product.isEmpty()){
                        return true;
                    }
                    totalAmount.updateAndGet(value -> value.add(product.get().getUnitPrice()));
                    return false;
                })
                .collect(Collectors.toSet());
        if(!ids.isEmpty()) throw new NotFoundException("Product(s) with id(s) " + ids + " are not found");

        Order order = orderRepository.save(OrderRequest.toEntity(totalAmount.get(), customer));

        requests.forEach(req -> {
            OrderItem.OrderItemId orderItemId = new OrderItem.OrderItemId(order.getOrderId(), req.productId());
            orderItemRepository.save(new OrderItem(orderItemId, order, productRepository.findById(req.productId()).get(), req.quantity()));
        });
        List<ProductResponse> products = productRepository.findAllById(requests.stream().map(OrderRequest::productId).toList()).stream().map(ProductResponse::toProductResponse).toList();
        return new OrderResponse(order.getOrderId(), order.getOrderDate(), order.getTotalAmount(), order.getStatus(), CustomerResponse.toCustomerResponse(customer), products);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        return null;
    }

    @Override
    public PaginationResponseAPI<OrderResponse> getAllOrders(Integer page, Integer size, OrderProperty orderProperty, Sort.Direction direction, Long customerId) {
        return null;
    }

    @Override
    public OrderResponse updateOrderById(Long id, OrderRequest request) {
        return null;
    }

    @Override
    public void deleteOrderById(Long id) {

    }
}
