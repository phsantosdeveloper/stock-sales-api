package dev.pedro.stock_sales.repository;

import dev.pedro.stock_sales.domain.Category;
import dev.pedro.stock_sales.tests.Factory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
public class CategoryRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18-alpine");

    @Autowired
    private CategoryRepository repository;

    private Long existingId;
    private Long otherExistingId;
    private Long nonExistingId;
    private Long countTotalCategories;

    @BeforeEach
    public void setUp() {
        existingId = 1L;
        otherExistingId = 2L;
        nonExistingId = 999L;
        countTotalCategories = repository.count();
    }

    @Test
    public void existsByNameIgnoreCaseShouldReturnTrueWhenNameExistsWithDifferentCase() {
        boolean result = repository.existsByNameIgnoreCase("BEVERAGES");

        Assertions.assertTrue(result);
    }

    @Test
    public void existsByNameIgnoreCaseShouldReturnFalseWhenNameDoesNotExist() {
        boolean result = repository.existsByNameIgnoreCase("Frozen");

        Assertions.assertFalse(result);
    }

    @Test
    public void existsByNameIgnoreCaseAndIdNotShouldReturnFalseWhenNameBelongsToSameCategory() {
        boolean result = repository.existsByNameIgnoreCaseAndIdNot("beverages", existingId);

        Assertions.assertFalse(result);
    }

    @Test
    public void existsByNameIgnoreCaseAndIdNotShouldReturnTrueWhenNameBelongsToAnotherCategory() {
        boolean result = repository.existsByNameIgnoreCaseAndIdNot("beverages", otherExistingId);

        Assertions.assertTrue(result);
    }

    @Test
    public void findByIdShouldReturnNonEmptyOptionalWhenIdExists() {
        Optional<Category> result = repository.findById(existingId);

        Assertions.assertTrue(result.isPresent());
    }

    @Test
    public void findByIdShouldReturnEmptyOptionalWhenIdDoesNotExist() {
        Optional<Category> result = repository.findById(nonExistingId);

        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void saveShouldPersistWithGeneratedIdWhenIdIsNull() {
        Category category = Factory.createCategoryIdNull();

        Category result = repository.save(category);

        Assertions.assertNotNull(result.getId());
        Assertions.assertEquals(countTotalCategories + 1, repository.count());
    }

    @Test
    public void deleteShouldRemoveCategoryWhenItHasNoProducts() {
        Category category = repository.save(Factory.createCategoryIdNull());

        repository.delete(category);
        repository.flush();

        Assertions.assertTrue(repository.findById(category.getId()).isEmpty());
    }
}
