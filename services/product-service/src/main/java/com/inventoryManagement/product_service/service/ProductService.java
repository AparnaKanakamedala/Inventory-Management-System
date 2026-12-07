package com.inventoryManagement.product_service.service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.inventoryManagement.product_service.entity.Product;
import com.inventoryManagement.product_service.exceptions.DuplicateProductException;
import com.inventoryManagement.product_service.exceptions.ProductNotFoundForTenantException;
import com.inventoryManagement.product_service.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product createProduct(
            UUID tenantID,
            String sku,
            String name,
            String description,
            BigDecimal price) {
        // TBD
        // check if product with same SKU already exists
        if (productRepository.existsByTenantIDAndSku(tenantID, sku)) {
            throw new DuplicateProductException("Product with SKU " + sku + " already exists for this tenant");
        }

        // create timestamp
        OffsetDateTime now = OffsetDateTime.now();

        Product product = new Product();

        product.setId(UUID.randomUUID());
        product.setTenantID(tenantID);
        product.setSku(sku);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setActive(true);
        product.setCreatedAt(now);
        product.setUpdatedAt(now);

        return productRepository.save(product);
    }

    @Transactional
    public List<Product> getProductByTenant(UUID tenantID) {
        // TBD
        if (tenantID == null) {
            throw new IllegalArgumentException("Tenant ID cannot be null");
        }
        return productRepository.findByTenantID(tenantID);
    }

    @Transactional
    public Product getProductById(UUID tenantID, UUID productID) {
        // TBD
        if (tenantID == null || productID == null) {
            throw new IllegalArgumentException("Tenant ID and Product ID cannot be null");
        }

        return productRepository.findByTenantIDAndId(tenantID, productID)
                .orElseThrow(() -> new ProductNotFoundForTenantException("Product not found for the given tenant"));
    }
}
