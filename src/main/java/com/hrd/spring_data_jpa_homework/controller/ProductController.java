package com.hrd.spring_data_jpa_homework.controller;

import com.hrd.spring_data_jpa_homework.base.BaseController;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.base.ResponseAPI;
import com.hrd.spring_data_jpa_homework.response.ProductResponse;
import com.hrd.spring_data_jpa_homework.enumeration.ProductProperty;
import com.hrd.spring_data_jpa_homework.request.ProductRequest;
import com.hrd.spring_data_jpa_homework.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<ResponseAPI<ProductResponse>> addProduct(@RequestBody @Valid ProductRequest request) {
        return response("Product has been created successfully.", productService.addProduct(request), HttpStatus.CREATED);
    }

    @GetMapping("/{product-id}")
    @Operation(summary = "Get product by ID", description = "Retrieves the details of a product using the specified product ID.")
    public ResponseEntity<ResponseAPI<ProductResponse>> getProductById(@PathVariable("product-id") Long id) {
        return response("Product details retrieved successfully.", productService.getProductById(id));
    }

    @GetMapping
    @Operation(summary = "Get paginated list of products", description = "Retrieves a list of products in paginated format. You can specify the page number, page size, sorting property (from `ProductProperty` enum), and sort direction.")
    public ResponseEntity<ResponseAPI<PaginationResponseAPI<ProductResponse>>> getAllProducts(
            @RequestParam(value = "page", defaultValue = "1") Integer page,
            @RequestParam(value = "size", defaultValue = "10") Integer size,
            @RequestParam ProductProperty productProperty,
            @RequestParam Sort.Direction direction
    ) {
        return response("Product list retrieved successfully.", productService.getAllProducts(page, size, productProperty, direction));
    }

    @PutMapping("/{product-id}")
    @Operation(summary = "Update product by ID", description = "Updates the details of an existing product using the provided product ID and `ProductRequest` payload.")
    public ResponseEntity<ResponseAPI<ProductResponse>> updateProductById(@PathVariable("product-id") Long id, @RequestBody @Valid ProductRequest request) {
        return response("Product has been updated successfully.", productService.updateProductById(id, request));
    }

    @DeleteMapping("/{product-id}")
    @Operation(summary = "Delete product by ID", description = "Deletes an existing product from the system using the specified product ID.")
    public ResponseEntity<ResponseAPI<Object>> deleteProductById(@PathVariable("product-id") Long id) {
        productService.deleteProductById(id);
        return response("Product has been deleted successfully.", HttpStatus.OK);
    }
}
