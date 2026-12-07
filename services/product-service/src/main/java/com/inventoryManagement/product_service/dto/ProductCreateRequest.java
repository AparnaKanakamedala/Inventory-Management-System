package com.inventoryManagement.product_service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductCreateRequest(

        @NotBlank @Size(max = 100) String sku,

        @NotBlank @Size(max = 255) String name,

        String description,

        @NotNull @DecimalMin(value = "0.00") BigDecimal price) {
}
