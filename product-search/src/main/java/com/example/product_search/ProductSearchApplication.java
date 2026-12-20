package com.example.product_search;

import com.example.product_search.entity.Product;
import com.example.product_search.repository.ProductRepository;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class ProductSearchApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				ProductSearchApplication.class, args);
	}

	@Bean
	@Profile("!test")
	CommandLineRunner loadData(ProductRepository repository) {

		return args -> {

			if (repository.count() == 0) {

				repository.save(new Product(
						"Alpha Drill", "TOOLS", 100.00, true));

				repository.save(new Product(
						"Alpha Driver", "TOOLS", 120.00, true));

				repository.save(new Product(
						"Alpha Notebook", "OFFICE", 25.00, true));

				repository.save(new Product(
						"Beta Laptop", "ELECTRONICS", 800.00, true));

				repository.save(new Product(
						"Beta Keyboard", "ELECTRONICS", 50.00, true));

				repository.save(new Product(
						"Gamma Drill", "TOOLS", 150.00, true));

				System.out.println("Sample products inserted!");
			}
		};
	}
}
