package com.jacaco_coverage.switch_statement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;

@SpringBootApplication
public class SwitchStatementApplication {

	public static void main(String[] args) {
		SpringApplication.run(SwitchStatementApplication.class, args);
	}

	protected String checkData(List<String> datas) {
		datas.forEach(data -> {
			switch(data) {
				case "a" -> System.out.println("first data");
				case "b" -> System.out.println("second data");
				case "c" -> System.out.println("third data");
				default -> System.out.println("default data");
			};
		});
		return null;
	};
}
