package com.inventoryManagement.product_service.exceptions;

public class ProductNotFoundForTenantException extends RuntimeException {
    public ProductNotFoundForTenantException(String message) {
        super(message);
    }

}
