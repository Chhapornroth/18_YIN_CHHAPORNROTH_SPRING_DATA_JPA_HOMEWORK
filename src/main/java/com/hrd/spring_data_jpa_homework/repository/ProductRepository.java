package com.hrd.spring_data_jpa_homework.repository;

import com.hrd.spring_data_jpa_homework.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
