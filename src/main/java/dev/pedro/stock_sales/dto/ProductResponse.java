package dev.pedro.stock_sales.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String barcode,
        Integer stockQuantity,
        List<CategoryResponse> categories
) {
}
