package com.klu.product_search_app;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.klu.product_search_app.entity.Product;
import com.klu.product_search_app.repository.ProductRepository;
@SpringBootApplication
public class ProductSearchAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(ProductSearchAppApplication.class, args);
	}
	// 🔥 Insert sample data automatically
	@Bean
	public org.springframework.boot.CommandLineRunner run(ProductRepository repo) {
		return args -> {
			repo.save(new Product(null, "Laptop", "Electronics", 50000));
			repo.save(new Product(null, "Phone", "Electronics", 20000));
			repo.save(new Product(null, "Shoes", "Fashion", 2000));
			repo.save(new Product(null, "Watch", "Fashion", 3000));
		};
	}
}