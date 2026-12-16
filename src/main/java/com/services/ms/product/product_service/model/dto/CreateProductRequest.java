package com.services.ms.product.product_service.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.math.BigDecimal;

@Getter
@Builder
@AllArgsConstructor
public class CreateProductRequest {

    @NotEmpty(message = "The field name cannot be empty or null.")
    private String name;

    private String description;

    @NotNull(message = "The field price cannot be null.")
    private BigDecimal price;

    @NotNull(message = "The field categoryId cannot be null.")
    private Long categoryId;

}