package com.gdomcasb.aad;

import com.gdomcasb.aad.application.ConversorFormatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class AadApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AadApplication.class, args);
	}

    @Override
    public void run(String... args) {
        ConversorFormatos app = new ConversorFormatos();
        app.ejecutar();
    }

}
