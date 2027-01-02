package pedro.dev.stock_sales.mapper;

import org.springframework.stereotype.Component;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.dto.ProductRequestDTO;
import pedro.dev.stock_sales.dto.ProductResponseDTO;
import pedro.dev.stock_sales.model.Category;
import pedro.dev.stock_sales.model.Product;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO request, Category category) {
        return Product.builder()
                .name(request.name())
                .price(request.price())
                .barcode(request.barcode())
                .category(category)
                .build();
    }

    public void update(ProductRequestDTO request, Product product, Category category) {
        product.setName(request.name());
        product.setPrice(request.price());
        product.setBarcode(request.barcode());
        product.setCategory(category);
    }

    public ProductResponseDTO toResponse(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getBarcode(),
                product.getStockQuantity(),
                new CategoryResponseDTO(product.getCategory().getId(),
                        product.getCategory().getName())
        );
    }
}
