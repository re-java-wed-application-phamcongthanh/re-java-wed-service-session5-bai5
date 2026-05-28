package com.example.demo;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demoData(ProductRepository repository) {
		return args -> {
			repository.save(new Product(null, "Điện thoại iPhone 15", 25000000));
			repository.save(new Product(null, "Laptop Dell XPS 13", 35000000));
			repository.save(new Product(null, "Chuột không dây Logitech", 500000));
			System.out.println("Đã thêm dữ liệu mẫu (demo) thành công vào database!");
		};
	}

}
