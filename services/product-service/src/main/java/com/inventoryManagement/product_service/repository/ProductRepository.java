package com.inventoryManagement.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventoryManagement.product_service.entity.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findByTenantIDAndSku(UUID tenantID, String sku);

    Optional<Product> findByTenantIDAndId(UUID tenantID, UUID productID);

    List<Product> findByTenantID(UUID tenantID);

    List<Product> findByTenantIDAndActive(UUID tenantID, Boolean active);

    boolean existsByTenantIDAndSku(UUID tenantID, String sku);

    boolean existsByTenantIDAndId(UUID tenantID, UUID productID);
}
