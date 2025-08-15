package com.hrd.spring_data_jpa_homework.controller;

import com.hrd.spring_data_jpa_homework.base.BaseController;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.base.ResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Product;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import com.hrd.spring_data_jpa_homework.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController extends BaseController {
    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Create a new product", description = "Creates a new product record in the system using the provided `ProductRequest` payload. Returns the details of the newly created product.")
    public ResponseEntity<ResponseAPI<Product>> addProduct(@RequestBody @Valid ProductRequest request) {
        return response("Product has been created successfully.", productService.addProduct(request), HttpStatus.CREATED);
    }

    @GetMapping("/{product-id}")
    @Operation(summary = "Get product by ID", description = "Retrieves the details of a product using the specified product ID.")
    public ResponseEntity<ResponseAPI<Product>> getProductById(@PathVariable("product-id") Long id) {
        return response("Product details retrieved successfully.", productService.getProductById(id));
    }

    @GetMapping
    @Operation(summary = "Get paginated list of products", description = "Retrieves a list of products in paginated format. You can specify the page number, page size, sorting property (from `ProductProperty` enum), and sort direction.")
    public ResponseEntity<ResponseAPI<PaginationResponseAPI<Product>>> getAllProducts(
            @RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam ProductProperty productProperty,
            @RequestParam Sort.Direction direction
    ) {
        return response("Product list retrieved successfully.", productService.getAllProducts(page, size, productProperty, direction));
    }

    @PutMapping("/{product-id}")
    @Operation(summary = "Update product by ID", description = "Updates the details of an existing product using the provided product ID and `ProductRequest` payload.")
    public ResponseEntity<ResponseAPI<Product>> updateProductById(@PathVariable("product-id") Long id, @RequestBody @Valid ProductRequest request) {
        return response("Product has been updated successfully.", productService.updateProductById(id, request));
    }
}
