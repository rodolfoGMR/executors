package com.project.actuador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ActuadorApplication {

	public static void main(String[] args) {
		SpringApplication.run(ActuadorApplication.class, args);
	}

}
