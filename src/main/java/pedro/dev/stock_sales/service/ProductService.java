package pedro.dev.stock_sales.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pedro.dev.stock_sales.dto.ProductRequestDTO;
import pedro.dev.stock_sales.dto.ProductResponseDTO;
import pedro.dev.stock_sales.exception.DuplicateResourceException;
import pedro.dev.stock_sales.exception.InsufficientStockException;
import pedro.dev.stock_sales.exception.ResourceNotFoundException;
import pedro.dev.stock_sales.mapper.ProductMapper;
import pedro.dev.stock_sales.model.Category;
import pedro.dev.stock_sales.model.Product;
import pedro.dev.stock_sales.repository.CategoryRepository;
import pedro.dev.stock_sales.repository.ProductRepository;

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
    public Page<ProductResponseDTO> findAll(String name, Pageable pageable) {
        if(name != null) {
            Page<Product> products = repository.findByNameContainingIgnoreCase(name, pageable);
            return products.map(mapper::toResponse);
        }
        Page<Product> products = repository.findAll(pageable);
        return products.map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(Long id) {
        Product product = searchProduct(id);
        return mapper.toResponse(product);
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findByBarcode(String barcode) {
        Product product = repository.findByBarcode(barcode)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found, barcode: " + barcode));
        return mapper.toResponse(product);
    }

    @Transactional
    public ProductResponseDTO insert(ProductRequestDTO request) {
        validateBarcode(request.barcode());
        Category category = searchCategory(request.categoryId());
        Product product = mapper.toEntity(request, category);
        product = repository.save(product);
        return mapper.toResponse(product);
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {
        Product product = searchProduct(id);
        validateBarcode(request.barcode(), id);
        Category category = searchCategory(request.categoryId());
        mapper.update(request, product, category);
        product = repository.save(product);
        return mapper.toResponse(product);
    }

    @Transactional
    public ProductResponseDTO addStock(Long id, Integer quantity) {
        Product product = searchProductForUpdate(id);
        product.setStockQuantity(product.getStockQuantity() + quantity);
        return mapper.toResponse(product);
    }

    @Transactional
    public ProductResponseDTO removeStock(Long id, Integer quantity) {
        Product product = searchProductForUpdate(id);
        if(quantity > product.getStockQuantity()) {
            throw new InsufficientStockException("Insufficient stock for this operation");
        }
        product.setStockQuantity(product.getStockQuantity() - quantity);
        return mapper.toResponse(product);
    }

    @Transactional
    public void delete(Long id) {
        Product product = searchProduct(id);
        repository.delete(product);
    }

    private Product searchProduct(Long id) {
       return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found, id: " + id));
    }

    private Product searchProductForUpdate(Long id) {
        return repository.findByIdForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found, id: " + id));
    }

    private Category searchCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found, id: " + id));
    }

    private void validateBarcode(String barcode) {
        if(repository.existsByBarcode(barcode)) {
            throw new DuplicateResourceException("Barcode already exists, barcode: " + barcode);
        }
    }

    private void validateBarcode(String barcode, Long id) {
        if(repository.existsByBarcodeAndIdNot(barcode, id)) {
            throw new DuplicateResourceException("Barcode already exists, barcode: " + barcode);
        }
    }
}
