package com.osiel.medicos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.osiel.medicos", "com.example.demo"})
@EnableFeignClients
public class MsvMedicosApplication {

	
	public static void main(String[] args) {
		SpringApplication.run(MsvMedicosApplication.class, args);
	}

}
