package com.hrd.spring_data_jpa_homework.service;

import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import com.hrd.spring_data_jpa_homework.response.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;

public interface ProductService {
    ProductResponse addProduct(@Valid ProductRequest request);

    ProductResponse getProductById(Long id);

    PaginationResponseAPI<ProductResponse> getAllProducts(Integer page, Integer size, ProductProperty productProperty, Sort.Direction direction);

    ProductResponse updateProductById(Long id, @Valid ProductRequest request);

    void deleteProductById(Long id);
}
