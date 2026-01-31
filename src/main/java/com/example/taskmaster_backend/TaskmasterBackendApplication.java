package com.example.taskmaster_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TaskmasterBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskmasterBackendApplication.class, args);
	}

}
