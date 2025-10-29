package com.gdomcasb.aad.model;

import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
@Slf4j
@NoArgsConstructor
@Setter
public class LogManager {
    private String fileName = "app.log";
    private String encoding = "UTF-8";


    /**
     * Añadir un evento al log.
     */
    public void addEvent(String message) {
        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName, true), encoding)) {

            // Dar formato a la fecha,hora y mensaje
            String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            writer.write("[" + timeStamp + "] " + message + "\n");

            log.info("Evento añadido correctamente.");

        } catch (IOException e) {
            log.error("Error al escribir en el archivo: {}", e.getMessage());
        }
    }

    /**
     * Filtrar eventos por fecha
     */
    public void filterByDate(String date) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), encoding))) {

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                // Buscar la fecha directamente en la línea
                if (line.contains(date)) {
                    log.info(line);
                    found = true;
                }
            }

            if (!found) {
                log.info("No hay eventos registrados en esa fecha.");
            }

        } catch (IOException e) {
            log.error("Error al leer el archivo: {}", e.getMessage());
        }
    }
}