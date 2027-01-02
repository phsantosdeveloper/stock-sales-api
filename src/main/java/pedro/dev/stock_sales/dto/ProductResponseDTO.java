package pedro.dev.stock_sales.dto;

import java.math.BigDecimal;

public record ProductResponseDTO(
        Long id,
        String name,
        BigDecimal price,
        String barcode,
        Integer stockQuantity,
        CategoryResponseDTO category
) {
}
