package com.gdomcasb.aad;

import lombok.extern.slf4j.Slf4j;


import java.io.*;
import java.util.Scanner;

@Slf4j

public class GestionNotas {
    private static final String FICHERO = "alumnos.dat";
    private static Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        int opcion;
        do {
            log.info("\n--- GESTIÓN DE NOTAS ---");
            log.info("1. Insertar alumno");
            log.info("2. Consultar alumno por posición");
            log.info("3. Modificar nota");
            log.info("4. Salir");
            log.info("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> insertarAlumno();
                case 2 -> consultarAlumno();
                case 3 -> modificarNota();
                case 4 -> log.info("Saliendo...");
                default -> log.info("Opción no válida");
            }
        } while (opcion != 4);
    }

    private static void insertarAlumno() {
        try (RandomAccessFile raf = new RandomAccessFile(FICHERO, "rw")) {
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Nota: ");
            double nota = Double.parseDouble(sc.nextLine());

            // Mover al final (secuencial)
            raf.seek(raf.length());

            Alumno a = new Alumno(id, nombre, nota);
            a.escribir(raf);

            log.info("Alumno añadido correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void consultarAlumno() {
        try (RandomAccessFile raf = new RandomAccessFile(FICHERO, "r")) {
            System.out.print("Introduce la posición (empezando en 0): ");
            int pos = Integer.parseInt(sc.nextLine());

            long posicion = pos * Alumno.REGISTRO_TAM; // calcula el byte donde empieza el registro
            if (posicion >= raf.length()) {
                log.warn("No existe ese registro.");
                return;
            }

            raf.seek(posicion); // Mover el puntero al inicio del registro
            Alumno a = Alumno.leer(raf);
            log.info(a.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void modificarNota() {
        try (RandomAccessFile raf = new RandomAccessFile(FICHERO, "rw")) {
            System.out.print("Introduce la posición (empezando en 0): ");
            int pos = Integer.parseInt(sc.nextLine());

            long posicion = pos * Alumno.REGISTRO_TAM; // calcula el byte donde empieza el registro
            if (posicion >= raf.length()) {
               log.warn("No existe ese registro.");
                return;
            }

            raf.seek(posicion);
            Alumno a = Alumno.leer(raf);
            log.info("Alumno actual: " + a);

            System.out.print("Nueva nota: ");
            double nuevaNota = Double.parseDouble(sc.nextLine());
            a.setNota(nuevaNota);

            // Mover el puntero al inicio del registro seleccionado por el usuario
            raf.seek(posicion);
            a.escribir(raf); // reescribe el registro con la nueva nota

            log.info("Nota modificada correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

