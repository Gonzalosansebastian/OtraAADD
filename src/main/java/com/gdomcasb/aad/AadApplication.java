package com.gdomcasb.aad;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.File;
import java.io.IOException;

@SpringBootApplication
@Slf4j
public class AadApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AadApplication.class, args);
	}

    @Override
    public void run(String... args) throws IOException {

        Path ruta = Paths.get("alumnos.txt");
// Escribir en el fichero
        Files.writeString(ruta, "ID,Nombre\n1,Ana\n2,Juan", StandardCharsets.UTF_8);
// Leer del fichero
        String contenido = Files.readString(ruta, StandardCharsets.UTF_8);
        log.info("Contenido del fichero:");
        log.info(contenido);

    }
}
