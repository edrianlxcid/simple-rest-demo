package com.demo.simplerest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleRestApplication.class, args);
		System.out.println("\n==========================================================");
		System.out.println("🚀 ¡La aplicación ha arrancado correctamente!");
		System.out.println("🌍 Accede a la web desde tu navegador: http://localhost:8081");
		System.out.println("==========================================================\n");
	}
}
