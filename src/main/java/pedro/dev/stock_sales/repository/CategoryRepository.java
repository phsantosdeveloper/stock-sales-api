package pedro.dev.stock_sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pedro.dev.stock_sales.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}
