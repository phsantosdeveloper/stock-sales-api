package pedro.dev.stock_sales.repository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import pedro.dev.stock_sales.model.Category;
import pedro.dev.stock_sales.tests.TestcontainersConfig;

@DataJpaTest
@Import(TestcontainersConfig.class)
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository repository;

    private Category category;

    @BeforeEach
    void setUp() {
        category = repository.save(
                Category.builder().name("Category Test").build()
        );
    }

    @Test
    public void existsByNameShouldReturnTrueWhenNameExist() {
        Assertions.assertTrue(repository.existsByName("Category Test"));
    }

    @Test
    public void existsByNameShouldReturnFalseWhenNameNotExist() {
        Assertions.assertFalse(repository.existsByName("Non Existent"));
    }

    @Test
    public void existsByNameAndIdNotShouldReturnTrueWhenNameBelongsToAnotherId() {
        Category other = repository.save(
                Category.builder().name("Other Category").build());

        Assertions.assertTrue(repository.existsByNameAndIdNot("Category Test", other.getId()));
    }

    @Test
    public void existsByNameAndIdNotShouldReturnFalseWhenNameBelongsToSameId() {
        Assertions.assertFalse(repository.existsByNameAndIdNot("Category Test", category.getId()));
    }
}
