package com.hrd.spring_data_jpa_homework.service.imlementation;

import com.hrd.spring_data_jpa_homework.base.Pagination;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Product;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.exception.NotFoundException;
import com.hrd.spring_data_jpa_homework.repository.ProductRepository;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import com.hrd.spring_data_jpa_homework.response.ProductResponse;
import com.hrd.spring_data_jpa_homework.service.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductResponse addProduct(ProductRequest request) { return ProductResponse.toProductResponse(productRepository.save(request.toEntity())); }

    @Override
    public ProductResponse getProductById(Long id) { return ProductResponse.toProductResponse(productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"))); }

    @Override
    public PaginationResponseAPI<ProductResponse> getAllProducts(Integer page, Integer size, ProductProperty productProperty, Sort.Direction direction) {
        Page<Product> list = productRepository.findAll(PageRequest.of(page - 1, size, direction, productProperty.getValue()));
        return PaginationResponseAPI.<ProductResponse>builder()
                .items(list.getContent().stream().map(ProductResponse::toProductResponse).toList())
                .pagination(Pagination.builder()
                        .totalElements(list.getTotalElements())
                        .currentPage(page)
                        .pageSize(size)
                        .totalPages(list.getTotalPages()).build()).build();
    }

    @Override
    public ProductResponse updateProductById(Long id, ProductRequest request) {
        Product product = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));
        product =  request.toEntity(product.getProductId());
        return ProductResponse.toProductResponse(productRepository.save(product));
    }

    @Override
    public void deleteProductById(Long id) {
        productRepository.delete(productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found")));
    }
}
