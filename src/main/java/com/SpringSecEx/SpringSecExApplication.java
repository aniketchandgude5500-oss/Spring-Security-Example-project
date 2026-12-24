package com.SpringSecEx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.SpringSecEx.model")
public class SpringSecExApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecExApplication.class, args);
	}

}
