package dev.pedro.stock_sales.repository;

import dev.pedro.stock_sales.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByBarcode(String barcode);
    boolean existsByBarcodeAndIdNot(String barcode, Long id);
    boolean existsByCategoriesId(Long id);
    Optional<Product> findByBarcode(String barcode);
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
