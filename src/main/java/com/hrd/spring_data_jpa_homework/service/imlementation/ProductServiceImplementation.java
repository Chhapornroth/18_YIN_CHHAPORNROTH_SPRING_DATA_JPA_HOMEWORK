package com.hrd.spring_data_jpa_homework.service.imlementation;

import com.hrd.spring_data_jpa_homework.base.Pagination;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Product;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.exception.NotFoundException;
import com.hrd.spring_data_jpa_homework.repository.ProductRepository;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import com.hrd.spring_data_jpa_homework.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Product addProduct(ProductRequest request) { return productRepository.save(request.toEntity()); }

    @Override
    public Product getProductById(Long id) { return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found")); }

    @Override
    public PaginationResponseAPI<Product> getAllProducts(Integer page, Integer size, ProductProperty productProperty, Sort.Direction direction) {
        Page<Product> list = productRepository.findAll(PageRequest.of(page - 1, size, direction, productProperty.name().toLowerCase()));
        return PaginationResponseAPI.<Product>builder()
                .items(list.getContent())
                .pagination(Pagination.builder()
                        .totalElements(list.getTotalElements())
                        .currentPage(list.getNumber())
                        .pageSize(list.getSize())
                        .totalPages(list.getTotalPages()).build()).build();
    }

    @Override
    public Product updateProductById(Long id, ProductRequest request) {
        return null;
    }
}
