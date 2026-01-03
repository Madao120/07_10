package com.example.myapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.myapp.domain.Cuenta;
import com.example.myapp.domain.Genero;
import com.example.myapp.services.CuentaService;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		SpringApplication.run(Main.class, args);
	}

	@Bean
	CommandLineRunner initData(CuentaService empleadoService) {
		return args -> {
			empleadoService.añadir(new Cuenta(null, "José López", "jlp@mail.com", 18000d, true, Genero.MASCULINO));
			empleadoService.añadir(new Cuenta(null, "Ana García", "anag@mail.com", 20000d, false,	Genero.FEMENINO));
		};
	}

}
