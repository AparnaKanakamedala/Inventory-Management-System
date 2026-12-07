package com.inventoryManagement.product_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // You can add exception handling methods here to handle exceptions globally
    @ExceptionHandler(DuplicateProductException.class)
    public ResponseEntity handleDuplicateProductException(DuplicateProductException ex) {
        return new ResponseEntity(ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ProductNotFoundForTenantException.class)
    public ResponseEntity handleProductNotFoundForTenantException(ProductNotFoundForTenantException ex) {
        return new ResponseEntity(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}