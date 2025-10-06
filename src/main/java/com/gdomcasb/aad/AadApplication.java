package com.gdomcasb.aad;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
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

        try (BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream("C:\\Users\\Gonzalo\\Documents\\Workspace\\src\\main\\resources\\imagen.jpg"))) {
            byte[] buffer = new byte[1024];
            int bytesLeidos;
            int total = 0;
            while ((bytesLeidos = bis.read(buffer)) != -1) {
                total += bytesLeidos;
            }
            System.out.println("Imagen leída con éxito. Total bytes: " + total);
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }
}
