package br.edu.infnet.feriado_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FeriadoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeriadoApiApplication.class, args);
	}

}
