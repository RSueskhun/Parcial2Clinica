package com.example.Parcial2Clinica;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Parcial2ClinicaApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure()
				.directory("./")   // raíz del proyecto
				.ignoreIfMissing()
				.load();

		SpringApplication.run(Parcial2ClinicaApplication.class, args);
	}
}
