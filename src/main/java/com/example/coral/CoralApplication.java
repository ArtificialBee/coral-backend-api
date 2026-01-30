package com.example.coral;

import com.example.coral.controllers.api.HelloController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoralApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoralApplication.class, args);
		HelloController helloControler = new HelloController();

		helloControler.hello();
	}

}
