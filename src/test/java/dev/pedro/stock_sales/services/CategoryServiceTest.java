package dev.pedro.stock_sales.services;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.dto.CategoryRequest;
import dev.pedro.stock_sales.dto.CategoryResponse;
import dev.pedro.stock_sales.exception.DuplicateNameException;
import dev.pedro.stock_sales.exception.NotAllowedException;
import dev.pedro.stock_sales.exception.ResourceNotFoundException;
import dev.pedro.stock_sales.mapper.CategoryMapper;
import dev.pedro.stock_sales.repository.CategoryRepository;
import dev.pedro.stock_sales.repository.ProductRepository;
import dev.pedro.stock_sales.service.CategoryService;
import dev.pedro.stock_sales.tests.Factory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository repository;

    @Mock
    private ProductRepository productRepository;

    @Spy
    private CategoryMapper mapper = new CategoryMapper();

    @InjectMocks
    private CategoryService service;

    private Long existingId;
    private Long nonExistingId;
    private Category cat;
    private CategoryRequest req;
    private CategoryRequest otherReq;
    private List<Category> cats;

    @Captor
    private ArgumentCaptor<Category> catCaptor;

    @BeforeEach
    public void setUp() {
        existingId = 1L;
        nonExistingId = 99L;
        cat = Factory.createCategory();
        req = Factory.createCategoryRequest();
        otherReq = Factory.createCategoryRequestOther();
        cats = List.of(cat);
    }

    @Test
    public void findAllShouldReturnCategoryResponseList() {
        when(repository.findAll()).thenReturn(cats);

        List<CategoryResponse> result = service.findAll();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(cat.getName(), result.get(0).name());
        Assertions.assertEquals(1, result.size());
    }

    @Test
    public void findByIdShouldReturnCategoryResponseWhenIdExists() {
        when(repository.findById(existingId)).thenReturn(Optional.of(cat));

        CategoryResponse result = service.findById(existingId);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(cat.getName(), result.name());
        verify(repository).findById(existingId);
    }

    @Test
    public void findByIdShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.findById(nonExistingId);
                }
        );

        verify(repository, times(1)).findById(nonExistingId);
    }

    @Test
    public void insertShouldReturnCategoryResponseWhenValidData() {
        when(repository.existsByNameIgnoreCase(req.name())).thenReturn(false);
        when(repository.save(any(Category.class))).thenReturn(cat);

        CategoryResponse result = service.insert(req);

        verify(repository, times(1)).save(catCaptor.capture());
        Category catSaved = catCaptor.getValue();
        Assertions.assertEquals(req.name(), catSaved.getName());
        Assertions.assertEquals(existingId, result.id());
    }

    @Test
    public void insertShouldThrowDuplicateNameExceptionWhenNameAlreadyExists() {
        when(repository.existsByNameIgnoreCase(req.name())).thenReturn(true);

        Assertions.assertThrows(
                DuplicateNameException.class, () -> {
                    service.insert(req);
                }
        );

        verify(repository, never()).save(any());
    }

    @Test
    public void updateShouldReturnCategoryResponseWhenIdExists() {
        when(repository.findById(existingId)).thenReturn(Optional.of(cat));
        when(repository.existsByNameIgnoreCaseAndIdNot(otherReq.name(), existingId)).thenReturn(false);
        when(repository.save(any())).thenReturn(cat);

        CategoryResponse result = service.update(existingId, otherReq);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(cat.getId(), result.id());
        Assertions.assertEquals(otherReq.name(), result.name());

        verify(repository, times(1)).findById(existingId);
        verify(repository, times(1)).save(cat);
    }

    @Test
    public void updateShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.update(nonExistingId, req);
                }
        );

        verify(repository, times(1)).findById(nonExistingId);
        verify(repository, never()).save(any());
    }

    @Test
    public void updateShouldThrowDuplicateNameExceptionWhenNameBelongsToAnotherCategory() {
        when(repository.findById(existingId)).thenReturn(Optional.of(cat));
        when(repository.existsByNameIgnoreCaseAndIdNot(req.name(), existingId)).thenReturn(true);

        Assertions.assertThrows(
                DuplicateNameException.class, () -> {
                    service.update(existingId, req);
                }
        );

        verify(repository, times(1)).findById(existingId);
        verify(repository, never()).save(any());
    }

    @Test
    public void deleteShouldDeleteCategoryWhenIdExists() {
        when(repository.findById(existingId)).thenReturn(Optional.of(cat));

        Assertions.assertDoesNotThrow(
                () -> service.delete(existingId)
        );

        verify(repository, times(1)).findById(existingId);
        verify(repository, times(1)).delete(cat);
    }

    @Test
    public void deleteShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                ResourceNotFoundException.class, () -> {
                    service.delete(nonExistingId);
                }
        );

        verify(repository, times(1)).findById(nonExistingId);
    }

    @Test
    public void deleteShouldThrowNotAllowedExceptionWhenCategoryHasProducts() {
        when(repository.findById(existingId)).thenReturn(Optional.of(cat));
        when(productRepository.existsByCategoriesId(existingId)).thenReturn(true);

        Assertions.assertThrows(NotAllowedException.class, () -> service.delete(existingId));

        verify(repository, never()).delete(any());
    }
}
