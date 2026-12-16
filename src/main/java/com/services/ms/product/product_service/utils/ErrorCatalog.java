package com.services.ms.product.product_service.utils;


import com.services.ms.product.product_service.exceptions.CategoryNotFoundException;
import lombok.Getter;

@Getter
public enum ErrorCatalog {

    PRODUCT_NOT_FOUND("ERR_PROD_001", "Product not found"),
    INVALID_PRODUCT("ERR_PROD_002", "Invalid Product Parameters"),
    CATEGORY_NOT_FOUND("ERR_CAT_001", "Categoy not found"),

    GENERIC_ERROR("ERR_GEN_001", "An unexpected error ocurred.");

    private final String code;
    private final String message;

    ErrorCatalog(String code, String message) {
        this.code = code;
        this.message = message;
    }

}
