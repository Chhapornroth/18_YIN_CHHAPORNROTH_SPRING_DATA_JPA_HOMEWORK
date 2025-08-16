package com.hrd.spring_data_jpa_homework.repository;

import com.hrd.spring_data_jpa_homework.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
