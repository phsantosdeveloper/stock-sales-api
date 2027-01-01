package pedro.dev.stock_sales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequestDTO(

        @NotBlank(message = "Name required")
        @Size(max = 100, message = "Field must have a maximum of 100 characters")
        String name
) {
}
