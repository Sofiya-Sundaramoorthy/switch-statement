package com.jacaco_coverage.switch_statement;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.util.List;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SwitchStatementApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testData() {
		var application = new SwitchStatementApplication();
		var result1 = application.checkData(List.of("a", "b", "c", "d"));
		assertNull(result1);
	}
}
