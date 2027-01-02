package pedro.dev.stock_sales.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockMovementDTO(
        @NotNull(message = "Quantity is required")
        @Positive(message = "Field of being positive")
        Integer quantity
) {
}
