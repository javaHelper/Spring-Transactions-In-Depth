package com.project.bit_and_bite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class BitAndBiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(BitAndBiteApplication.class, args);
	}

}
