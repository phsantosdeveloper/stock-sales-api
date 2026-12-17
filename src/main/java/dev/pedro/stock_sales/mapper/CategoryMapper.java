package dev.pedro.stock_sales.mapper;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.dto.CategoryRequest;
import dev.pedro.stock_sales.dto.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest req) {
        return Category.builder()
                .name(req.name())
                .build();
    }

    public void merge(Category cat, CategoryRequest req) {
        cat.setName(req.name());
    }

    public CategoryResponse toResponse(Category cat) {
        return new CategoryResponse(
                cat.getId(),
                cat.getName()
        );
    }
}
