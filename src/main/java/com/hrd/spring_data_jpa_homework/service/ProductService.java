package com.hrd.spring_data_jpa_homework.service;

import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Product;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;

public interface ProductService {
    Product addProduct(@Valid ProductRequest request);

    Product getProductById(Long id);

    PaginationResponseAPI<Product> getAllProducts(Integer page, Integer size, ProductProperty productProperty, Sort.Direction direction);

    Product updateProductById(Long id, @Valid ProductRequest request);
}
