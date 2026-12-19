package dev.pedro.stock_sales.mapper;

import dev.pedro.stock_sales.domain.Product;
import dev.pedro.stock_sales.dto.ProductRequest;
import dev.pedro.stock_sales.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public ProductMapper(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public Product toEntity(ProductRequest req) {
        return Product.builder()
                .name(req.name())
                .description(req.description())
                .price(req.price())
                .barcode(req.barcode())
                .stockQuantity(0)
                .build();
    }

    public void merge(Product prod, ProductRequest req) {
        prod.setName(req.name());
        prod.setDescription(req.description());
        prod.setPrice(req.price());
        prod.setBarcode(req.barcode());
    }

    public ProductResponse toResponse(Product prod) {
        return new ProductResponse(
                prod.getId(),
                prod.getName(),
                prod.getDescription(),
                prod.getPrice(),
                prod.getBarcode(),
                prod.getStockQuantity(),
                prod.getCategories().stream()
                        .map(categoryMapper::toResponse).toList()
        );
    }
}
