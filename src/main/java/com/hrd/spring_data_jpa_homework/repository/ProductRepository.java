package com.hrd.spring_data_jpa_homework.repository;

import com.hrd.spring_data_jpa_homework.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
