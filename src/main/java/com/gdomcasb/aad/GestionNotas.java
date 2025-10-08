package com.gdomcasb.aad;

import java.io.*;
import java.util.Scanner;

public class GestionNotas {
    private static final String FICHERO = "alumnos.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE NOTAS ---");
            System.out.println("1. Insertar alumno");
            System.out.println("2. Consultar alumno por posición");
            System.out.println("3. Modificar nota");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> insertarAlumno();
                case 2 -> consultarAlumno();
                case 3 -> modificarNota();
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida");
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

            // Mover al final
            raf.seek(raf.length());

            Alumno a = new Alumno(id, nombre, nota);
            a.escribir(raf);

            System.out.println("Alumno añadido correctamente.");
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
                System.out.println("No existe ese registro.");
                return;
            }

            raf.seek(posicion); // Mover el puntero al inicio del registro
            Alumno a = Alumno.leer(raf);
            System.out.println(a);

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
                System.out.println("No existe ese registro.");
                return;
            }

            raf.seek(posicion);
            Alumno a = Alumno.leer(raf);
            System.out.println("Alumno actual: " + a);

            System.out.print("Nueva nota: ");
            double nuevaNota = Double.parseDouble(sc.nextLine());
            a.setNota(nuevaNota);

            // Mover el puntero al inicio del registro
            raf.seek(posicion);
            a.escribir(raf); // reescribe el registro con la nueva nota

            System.out.println("Nota modificada correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

