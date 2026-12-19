package dev.pedro.stock_sales.service;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.dto.CategoryRequest;
import dev.pedro.stock_sales.dto.CategoryResponse;
import dev.pedro.stock_sales.exception.DuplicateNameException;
import dev.pedro.stock_sales.exception.NotAllowedException;
import dev.pedro.stock_sales.exception.ResourceNotFoundException;
import dev.pedro.stock_sales.mapper.CategoryMapper;
import dev.pedro.stock_sales.repository.CategoryRepository;
import dev.pedro.stock_sales.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;
    private final ProductRepository productRepository;
    private final CategoryMapper mapper;

    public CategoryService(CategoryRepository repository, ProductRepository productRepository, CategoryMapper mapper) {
        this.repository = repository;
        this.productRepository = productRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll() {
        List<Category> categories = repository.findAll();
        return categories.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse findById(Long id) {
        Category cat = searchCategory(id);
        return mapper.toResponse(cat);
    }

    @Transactional
    public CategoryResponse insert(CategoryRequest req) {
        validateName(req.name());
        Category cat = mapper.toEntity(req);
        cat = repository.save(cat);
        return mapper.toResponse(cat);
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest req) {
        Category cat = searchCategory(id);
        validateName(req.name(), id);
        mapper.merge(cat, req);
        cat = repository.save(cat);
        return mapper.toResponse(cat);
    }

    @Transactional
    public void delete(Long id) {
        Category cat = searchCategory(id);
        if(productRepository.existsByCategoriesId(id)) {
            throw new NotAllowedException("It is not possible to delete a category that contains products");
        }
        repository.delete(cat);
    }

    private Category searchCategory(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found, id: " + id));
    }

    private void validateName(String name) {
        if(repository.existsByNameIgnoreCase(name)) {
            throw new DuplicateNameException("There is already a category with that name");
        }
    }

    private void validateName(String name, Long id) {
        if(repository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new DuplicateNameException("There is already a category with that name");
        }
    }

}
