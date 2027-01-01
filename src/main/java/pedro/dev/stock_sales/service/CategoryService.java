package pedro.dev.stock_sales.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pedro.dev.stock_sales.dto.CategoryRequestDTO;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.exception.DuplicateResourceException;
import pedro.dev.stock_sales.exception.ResourceNotFoundException;
import pedro.dev.stock_sales.mapper.CategoryMapper;
import pedro.dev.stock_sales.model.Category;
import pedro.dev.stock_sales.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public CategoryService(CategoryRepository repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponseDTO> findAll() {
        List<Category> list = repository.findAll();
        return list.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponseDTO findById(Long id) {
        Category category = searchCategory(id);
        return mapper.toResponse(category);
    }

    @Transactional
    public CategoryResponseDTO insert(CategoryRequestDTO request) {
        validateName(request.name());
        Category category = mapper.toEntity(request);
        category = repository.save(category);
        return mapper.toResponse(category);
    }

    @Transactional
    public CategoryResponseDTO update(Long id, CategoryRequestDTO request) {
        validateName(request.name(), id);
        Category category = searchCategory(id);
        mapper.update(request, category);
        category = repository.save(category);
        return mapper.toResponse(category);
    }

    @Transactional
    public void delete(Long id) {
        Category category = searchCategory(id);
        repository.delete(category);
    }

    private Category searchCategory(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found, id: " + id));
    }

    private void validateName(String name) {
        if(repository.existsByName(name)) {
            throw new DuplicateResourceException("Category already exists, name: " + name);
        }
    }

    private void validateName(String name, Long id) {
        if(repository.existsByNameAndIdNot(name, id)) {
            throw new DuplicateResourceException("Category already exists, name: " + name);
        }
    }
}
