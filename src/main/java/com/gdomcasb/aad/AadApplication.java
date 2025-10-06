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

        try {
            BufferedImage img = ImageIO.read(new File("imagen.jpg"));
// Escalar para que quepa en consola
            int newWidth = 80; // caracteres de ancho
            int newHeight = (img.getHeight() * newWidth) / img.getWidth();
            BufferedImage scaled = new BufferedImage(newWidth, newHeight,
                    BufferedImage.TYPE_INT_RGB);
            scaled.getGraphics().drawImage(img, 0, 0, newWidth, newHeight,
                    null);
            for (int y = 0; y < newHeight; y += 2) { // corregir proporción
                for (int x = 0; x < newWidth; x++) {
                    Color c = new Color(scaled.getRGB(x, y));
                    int r = c.getRed();
                    int g = c.getGreen();
                    int b = c.getBlue();
// ANSI escape code para color 24 bits
                    System.out.print("\u001B[38;2;" + r + ";" + g + ";" + b +
                            "m█");
                }
                System.out.println("\u001B[0m"); // reset color al final de
                //cada línea
            }
        } catch (IOException e) {
            System.out.println("Error al cargar la imagen: " +
                    e.getMessage());
        }
    }
}
