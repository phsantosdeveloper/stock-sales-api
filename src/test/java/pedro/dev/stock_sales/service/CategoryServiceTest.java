package pedro.dev.stock_sales.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import pedro.dev.stock_sales.dto.CategoryRequestDTO;
import pedro.dev.stock_sales.dto.CategoryResponseDTO;
import pedro.dev.stock_sales.exception.DuplicateResourceException;
import pedro.dev.stock_sales.exception.ResourceNotFoundException;
import pedro.dev.stock_sales.mapper.CategoryMapper;
import pedro.dev.stock_sales.model.Category;
import pedro.dev.stock_sales.repository.CategoryRepository;
import pedro.dev.stock_sales.tests.Factory;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository repository;

    @Spy
    private CategoryMapper mapper;

    @InjectMocks
    private CategoryService service;

    private Long existingId;
    private Long nonExistingId;
    private Category category;
    private CategoryRequestDTO request;

    @Captor
    private ArgumentCaptor<Category> categoryCaptor;

    @BeforeEach
    void setUp() {
        existingId = 1L;
        nonExistingId = 99L;
        category = Factory.createCategory();
        request = Factory.createCategoryRequestDTO();
    }

    @Test
    public void findAllShouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(category));

        List<CategoryResponseDTO> result = service.findAll();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(1L, result.get(0).id());
        Assertions.assertEquals("Bebidas", result.get(0).name());
    }

    @Test
    public void findByIdShouldReturnDtoWhenIdExist() {
        when(repository.findById(existingId)).thenReturn(Optional.of(category));

        CategoryResponseDTO result = service.findById(1L);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1L, result.id());
        Assertions.assertEquals("Bebidas", result.name());
    }

    @Test
    public void findByIdShouldThrowResourceNotFoundWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.findById(nonExistingId);
                }
        );
    }

    @Test
    public void insertShouldReturnDtoWhenValidData() {
        when(repository.existsByName(request.name())).thenReturn(false);
        when(repository.save(any(Category.class))).thenReturn(category);

        CategoryResponseDTO result = service.insert(request);

        verify(repository).save(categoryCaptor.capture());
        Category categorySaved = categoryCaptor.getValue();

        Assertions.assertNull(categorySaved.getId());
        Assertions.assertEquals(request.name(), categorySaved.getName());
        Assertions.assertEquals(existingId, result.id());
        Assertions.assertEquals(categorySaved.getName(), result.name());
    }

    @Test
    public void insertShouldThrowDuplicateResourceWhenNameIsDuplicate() {
        when(repository.existsByName(request.name())).thenReturn(true);

        Assertions.assertThrows(
                DuplicateResourceException.class, () -> {
                    service.insert(request);
                }
        );

        verify(repository, never()).save(any(Category.class));
    }

    @Test
    public void updateShouldReturnDtoWhenIdExistAndValidData() {
        CategoryRequestDTO request = new CategoryRequestDTO("Alimentos");

        when(repository.findById(existingId)).thenReturn(Optional.of(category));
        when(repository.existsByNameAndIdNot(request.name(), existingId)).thenReturn(false);
        when(repository.save(any(Category.class))).thenReturn(category);

        CategoryResponseDTO result = service.update(existingId, request);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(existingId, result.id());
        Assertions.assertEquals("Alimentos", result.name());

        verify(repository).save(category);
    }

    @Test
    public void updateShouldThrowResourceNotFoundWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.update(nonExistingId, request);
                }
        );

        verify(repository, never()).save(any());
    }

    @Test
    public void updateShouldThrowDuplicateResourceWhenDuplicateName() {
        CategoryRequestDTO request = new CategoryRequestDTO("Alimentos");

        when(repository.findById(existingId)).thenReturn(Optional.of(category));
        when(repository.existsByNameAndIdNot(request.name(), existingId)).thenReturn(true);

        Assertions.assertThrows(
                DuplicateResourceException.class, () -> {
                    service.update(existingId, request);
                }
        );

        Assertions.assertEquals("Bebidas", category.getName());
        verify(repository, never()).save(any());
    }

    @Test
    public void deleteShouldDeleteObjectWhenIdExist() {
        when(repository.findById(existingId)).thenReturn(Optional.of(category));

        Assertions.assertDoesNotThrow(() -> {
            service.delete(existingId);
                }
        );

        verify(repository).delete(category);
    }

    @Test
    public void deleteShouldThrowResourceNotFoundWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.delete(nonExistingId);
                }
        );

        verify(repository, never()).delete(any());
    }
}
