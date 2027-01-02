package pedro.dev.stock_sales.tests;

import pedro.dev.stock_sales.dto.CategoryRequestDTO;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.model.Category;

public class Factory {

    public static Category createCategory() {
        return Category.builder()
                .id(1L).name("Bebidas").build();
    }

    public static CategoryRequestDTO createCategoryRequestDTO() {
        return new CategoryRequestDTO("Bebidas");
    }

    public static CategoryResponseDTO createCategoryResponseDTO() {
        return new CategoryResponseDTO(1L, "Bebidas");
    }
}
