package com.inventoryManagement.product_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.inventoryManagement.product_service.dto.ProductCreateRequest;
import com.inventoryManagement.product_service.dto.ProductResponse;
import com.inventoryManagement.product_service.entity.Product;
import com.inventoryManagement.product_service.service.ProductService;

import jakarta.validation.Valid;

import java.util.UUID;
import java.util.List;

import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody ProductCreateRequest productCreateRequest) {
        // TBD

        // temporary tenant ID for testing
        UUID tenantID = UUID.fromString("00000000-0000-0000-0000-000000000001");
        Product product = productService.createProduct(
                tenantID,
                productCreateRequest.sku(),
                productCreateRequest.name(),
                productCreateRequest.description(),
                productCreateRequest.price());
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.isActive(),
                product.getCreatedAt());
    }

    @GetMapping("/get")
    public List<ProductResponse> getProducts() {
        UUID tenantID = UUID.fromString("00000000-0000-0000-0000-000000000001");
        List<Product> products = productService.getProductByTenant(tenantID);
        return products.stream().map(product -> new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.isActive(),
                product.getCreatedAt())).toList();
    }

    @GetMapping("/get/{id}")
    public ProductResponse getProductById(@PathVariable UUID id) {
        UUID tenantID = UUID.fromString("00000000-0000-0000-0000-000000000001");
        Product product = productService.getProductById(tenantID, id);
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.isActive(),
                product.getCreatedAt());
    }

}
