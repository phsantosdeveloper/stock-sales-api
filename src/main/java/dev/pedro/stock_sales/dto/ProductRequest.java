package dev.pedro.stock_sales.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Set;

public record ProductRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 80, message = "Name must be at most 80 characters long")
        String name,

        @Size(max = 2000, message = "Description must be at most 2000 characters long")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price should be positive")
        @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 digits and 2 decimal places")
        BigDecimal price,

        @Size(max = 50, message = "Barcode must have a maximum of 50 characters")
        String barcode,

        @NotEmpty(message = "At least one category is required")
        Set<Long> categoryIds
) {
    public ProductRequest {
        if (barcode != null && barcode.isBlank()) {
            barcode = null;
        }
    }
}
