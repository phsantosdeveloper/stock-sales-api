package pedro.dev.stock_sales;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import pedro.dev.stock_sales.tests.TestcontainersConfig;

@SpringBootTest
@Import(TestcontainersConfig.class)
class StockSalesApplicationTests {

	@Test
	void contextLoads() {
	}

}
