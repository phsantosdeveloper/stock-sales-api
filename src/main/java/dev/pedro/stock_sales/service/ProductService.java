package dev.pedro.stock_sales.service;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.domain.Product;
import dev.pedro.stock_sales.dto.ProductRequest;
import dev.pedro.stock_sales.dto.ProductResponse;
import dev.pedro.stock_sales.exception.DuplicateBarcodeException;
import dev.pedro.stock_sales.exception.InsufficientStockException;
import dev.pedro.stock_sales.exception.ResourceNotFoundException;
import dev.pedro.stock_sales.mapper.ProductMapper;
import dev.pedro.stock_sales.repository.CategoryRepository;
import dev.pedro.stock_sales.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, CategoryRepository categoryRepository, ProductMapper mapper) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> findAll(String name, Pageable pageable) {
        if(name != null) {
            Page<Product> prods = repository.findByNameContainingIgnoreCase(name, pageable);
            return prods.map(mapper::toResponse);
        }

        Page<Product> prods = repository.findAll(pageable);
        return prods.map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        Product prod = searchProduct(id);
        return mapper.toResponse(prod);
    }

    @Transactional(readOnly = true)
    public ProductResponse findByBarcode(String barcode) {
        Product prod = repository.findByBarcode(barcode)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found, barcode: " + barcode));
        return mapper.toResponse(prod);
    }

    @Transactional
    public ProductResponse insert(ProductRequest req) {
        validateBarcode(req.barcode());
        Product prod = mapper.toEntity(req);
        prod.getCategories().addAll(searchCategories(req.categoryIds()));
        prod = repository.save(prod);
        return mapper.toResponse(prod);
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest req) {
        Product prod = searchProduct(id);
        validateBarcode(req.barcode(), id);

        Set<Category> categories = searchCategories(req.categoryIds());
        prod.getCategories().clear();
        prod.getCategories().addAll(categories);

        mapper.merge(prod, req);
        return mapper.toResponse(prod);
    }

    @Transactional
    public ProductResponse addStock(Long id, Integer quantity) {
        Product prod = searchProduct(id);
        prod.setStockQuantity(prod.getStockQuantity() + quantity);
        return mapper.toResponse(prod);
    }

    @Transactional
    public ProductResponse removeStock(Long id, Integer quantity) {
        Product prod = searchProduct(id);

        if(quantity > prod.getStockQuantity()) {
            throw new InsufficientStockException("Insufficient stock for this transaction: available "
                    + prod.getStockQuantity() + ", requested " + quantity);
        }

        prod.setStockQuantity(prod.getStockQuantity() - quantity);
        return mapper.toResponse(prod);
    }

    @Transactional
    public void delete(Long id) {
        Product prod = searchProduct(id);
        repository.delete(prod);
    }

    private Product searchProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found, id: " + id));
    }

    private Set<Category> searchCategories(Set<Long> ids) {
        List<Category> categories = categoryRepository.findAllById(ids);

        if (categories.size() != ids.size()) {
            Set<Long> foundIds = categories.stream()
                    .map(Category::getId)
                    .collect(Collectors.toSet());

            List<Long> missingIds = ids.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();

            throw new ResourceNotFoundException("Categories not found, ids: " + missingIds);
        }

        return new HashSet<>(categories);
    }

    private void validateBarcode(String barcode) {
        if(barcode != null && repository.existsByBarcode(barcode)) {
            throw new DuplicateBarcodeException("Cannot add a product with this barcode: it is already in use");
        }
    }

    private void validateBarcode(String barcode, Long id) {
        if(barcode != null && repository.existsByBarcodeAndIdNot(barcode, id)) {
            throw new DuplicateBarcodeException("Unable to update the product with this barcode: it is already in use");
        }
    }
}
