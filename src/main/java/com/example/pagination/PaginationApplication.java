package com.example.pagination;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
public class PaginationApplication {

	public static void main(String[] args) {
		Runtime runtime = Runtime.getRuntime();
		long memory = runtime.totalMemory() - runtime.freeMemory();
		System.out.println("Used memory: " + memory / 1024 + "KB");

		SpringApplication.run(PaginationApplication.class, args);
	}

}
