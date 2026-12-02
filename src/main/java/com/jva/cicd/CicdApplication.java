package com.jva.cicd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/Hi")
public class CicdApplication {

	
	@GetMapping("/Hello")
	public String Hello() {
		return "Hello Spring-Boot";
		
	}
	public static void main(String[] args) {
		SpringApplication.run(CicdApplication.class, args);
	}

}
