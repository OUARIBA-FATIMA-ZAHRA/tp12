package com.example.spring_jwt_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.spring_jwt_api.repositories")
@EntityScan(basePackages = "com.example.spring_jwt_api.entities")
public class SpringJwtApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringJwtApiApplication.class, args);
		System.out.println("Spring Boot JWT API started successfully");
	}
}