package dev.pedro.stock_sales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(

        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 80, message = "Must be between 2 and 80 characters")
        String name
) {
}
