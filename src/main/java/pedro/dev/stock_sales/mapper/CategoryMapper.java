package pedro.dev.stock_sales.mapper;

import org.springframework.stereotype.Component;
import pedro.dev.stock_sales.dto.CategoryRequestDTO;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.model.Category;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO request) {
        return Category.builder().name(request.name()).build();
    }

    public void update(CategoryRequestDTO request, Category category) {
        category.setName(request.name());
    }

    public CategoryResponseDTO toResponse(Category category) {
        return new CategoryResponseDTO(
                category.getId(),
                category.getName()
        );
    }
}
