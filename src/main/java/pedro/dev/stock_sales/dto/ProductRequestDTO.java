package pedro.dev.stock_sales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequestDTO(

        @NotBlank(message = "Name is required")
        @Size(max = 255, message = "Field must have a maximum of 255 characters")
        String name,

        @NotNull(message = "Price is required")
        @Positive(message = "Must be positive")
        BigDecimal price,

        @NotBlank(message = "Barcode is required")
        @Size(max = 20, message = "Field must have a maximum of 20 characters")
        String barcode,

        @NotNull(message = "Category id is required")
        @Positive(message = "Must be positive")
        Long categoryId
) {
}
