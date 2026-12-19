package dev.pedro.stock_sales.repository;

import dev.pedro.stock_sales.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByCategoriesId(Long id);
}
