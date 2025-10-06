package com.gdomcasb.aad;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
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

        File carpeta = new File(".");
        File[] archivos = carpeta.listFiles();
        for (File archivo : archivos) {
            if (archivo.isDirectory()) {
                System.out.println("[DIR] " + archivo.getName());
            } else {
                System.out.println("[FILE] " + archivo.getName() +
                        " (" + archivo.length() + " bytes)");
            }
        }
    }
}
