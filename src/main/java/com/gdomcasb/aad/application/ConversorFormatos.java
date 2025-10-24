package com.gdomcasb.aad.application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.gdomcasb.aad.model.Alumno;
import lombok.extern.slf4j.Slf4j;
import static com.gdomcasb.aad.util.Constant.FILE_NOT_FOUND;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Slf4j

public class ConversorFormatos {

    private File csv = new File("alumnos.csv");
    private Scanner sc = new Scanner(System.in);



    public void ejecutar() {
        int opcion;
        do {
            log.info("\n--- Conversor de Formatos ---");
            log.info("1. Convertir en JSON");
            log.info("2. Convertir en XML");
            log.info("3. Salir");
            log.info("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> ConversorJSON(csv);
                case 2 -> ConversorXML(csv);
                case 3 -> {
                    log.info("Saliendo...");
                    System.exit(0);
                }
                default -> log.info("Opción no válida");
            }
        } while (opcion != 3);
    }

    //** Conversor de CSV a JSON**//
    public void ConversorJSON(File csv) {

        if (!csv.exists()) {
            log.error(FILE_NOT_FOUND + csv.getName());
            return;
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Alumno> ListaAlumnos = new ArrayList<>();
        File archivoJSON = new File("alumnos.json");
        boolean primeralinea = true;

        try (BufferedReader br = new BufferedReader(new FileReader(csv))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (primeralinea) {
                    primeralinea = false;
                    continue; // Saltar la primera línea (cabecera)
                }
                // Dividir la línea por comas y crear un objeto Alumno
                String[] datos = linea.split(",");
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                double nota = Double.parseDouble(datos[2]);
                Alumno alumno = new Alumno(id, nombre, nota);
                ListaAlumnos.add(alumno);
            }
            // Comprobar si el archivo JSON ya existe
            if (archivoJSON.exists()) {
                String respuesta;
                do {
                    log.info("El archivo JSON ya existe. ¿Deseas sobrescribirlo? (s/n): ");
                    respuesta = sc.nextLine().trim().toLowerCase();

                    if (!respuesta.equals("s") && !respuesta.equals("n")) {
                        log.error("Respuesta incorrecta, debes introducir 's' o 'n'");
                    }

                } while (!respuesta.equals("s") && !respuesta.equals("n"));

                if (respuesta.equals("n")) {
                    log.info("El archivo JSON no se ha sobreescrito.");
                    return;
                }
            }
            // Escribir la lista de alumnos en un archivo JSON
            mapper.writerWithDefaultPrettyPrinter().writeValue(archivoJSON, ListaAlumnos);
            log.info("JSON Creado correctamente.");
        } catch (IOException e) {
            log.error("Error al convertir a JSON: " + e.getMessage());
        }

    }

    //** Conversor de CSV a XML**//
    public void ConversorXML(File csv) {
        if (!csv.exists()) {
            log.error(FILE_NOT_FOUND + csv.getName());
            return;
        }
        File archivoXML = new File("alumnos.xml");
        XmlMapper mapper = new XmlMapper();
        List<Alumno> ListaAlumnos = new ArrayList<>();
        boolean primeralinea = true;
        try (BufferedReader br = new BufferedReader(new FileReader(csv))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (primeralinea) {
                    primeralinea = false;
                    continue; // Saltar la primera línea (cabecera)
                }
                // Dividir la línea por comas y crear un objeto Alumno
                String[] datos = linea.split(",");
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                double nota = Double.parseDouble(datos[2]);
                Alumno alumno = new Alumno(id, nombre, nota);
                ListaAlumnos.add(alumno);
            }
            // Escribir la lista de alumnos en un archivo XML
            if (archivoXML.exists()) {
                String respuesta;
                do {
                    log.info("El archivo XML ya existe. ¿Deseas sobrescribirlo? (s/n): ");
                    respuesta = sc.nextLine().trim().toLowerCase();

                    if (!respuesta.equals("s") && !respuesta.equals("n")) {
                        log.error("Respuesta incorrecta, debes introducir 's' o 'n'");
                    }

                } while (!respuesta.equals("s") && !respuesta.equals("n"));

                if (respuesta.equals("n")) {
                    log.info("El archivo XML no se ha sobreescrito.");
                    return;
                }
            }
            mapper.writerWithDefaultPrettyPrinter().writeValue(archivoXML, ListaAlumnos);
            log.info("XML Creado correctamente.");
        } catch (IOException e) {
            log.error("Error al convertir a XML: " + e.getMessage());
        }
    }
}


