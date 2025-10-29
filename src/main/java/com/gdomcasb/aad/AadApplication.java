package com.gdomcasb.aad;

import com.gdomcasb.aad.application.GestorLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@RequiredArgsConstructor
@Slf4j
public class AadApplication implements CommandLineRunner {

    private final GestorLog gestorLog;


	public static void main(String[] args) {
		SpringApplication.run(AadApplication.class, args);
	}

    @Override
    public void run(String... args) {
        gestorLog.ejecutar();
    }

}
