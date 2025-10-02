package com.gdomcasb.aad;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class ExploradorFicherosConPath {
    private static Scanner sc = new Scanner(System.in);

    // PRUEBAS CON PATH EN VEZ DE FILE NO FUNCIONA BIEN DEL TODO
    public static void main(String[] args) throws IOException {
        log.info("Introduce la ruta de un directorio");
        String ruta = sc.nextLine();

        Path directorio = Paths.get(ruta);

        if (!Files.exists(directorio) || !Files.isDirectory(directorio)) {
            log.error("La ruta introducida no es un directorio válido.");
            return;
        }

        int opcion;
        do {


            log.info("\n--- Menú ---");
            log.info("1. Crear un nuevo fichero");
            log.info("2. Mover un fichero");
            log.info("3. Borrar un fichero");
            log.info("4. Mostrar contenido del directorio");
            log.info("5. Cambiar de directorio");
            log.info("6. Salir");
            log.info("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> crearFichero(directorio);
                case 2 -> moverFichero(directorio);
                case 3 -> borrarFichero(directorio);
                case 4 -> mostrarContenido(directorio);
                case 5 -> cambiarDirectorio(directorio);
                case 6 -> log.info("Saliendo...");
                default -> log.warn("Opción no válida.");
            }


        }   while (opcion != 6);
    }
    private static void borrarFichero(Path directorio) {
        log.info("Introduce el nombre del fichero a borrar: ");
        String nombre = sc.nextLine();
        Path fichero = directorio.resolve(nombre);
        try {
            if (Files.exists(fichero)) {
                Files.delete(fichero);
                log.info("Fichero borrado.");
            } else {
                log.warn("El fichero no existe.");
            }
        } catch (IOException e) {
            log.error("Error al borrar el fichero: {}", e.getMessage());
        }
    }
    private static void moverFichero(Path directorio) {
        log.info("Introduce el nombre del fichero a mover: ");
        String nombre = sc.nextLine();
        Path fichero = directorio.resolve(nombre);

        if (Files.exists(fichero) && Files.isRegularFile(fichero)) {
            log.info("Introduce la ruta destino: ");
            String rutaDestino = sc.nextLine();
            Path destino = Paths.get(rutaDestino).resolve(nombre);

            try {
                Files.move(fichero, destino);
                log.info("Fichero movido correctamente.");
            } catch (IOException e) {
                log.error("Error al mover el fichero: {}", e.getMessage());
            }
        } else {
            log.warn("El fichero no existe.");
        }
    }
    private static void mostrarContenido(Path directorio) {
        log.info("\nContenido de: {}", directorio.toAbsolutePath());

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

            Files.list(directorio).forEach(p -> {
                try {
                    if (Files.isDirectory(p)) {
                        log.info("[DIR]  {}", p.getFileName());
                    } else {
                        log.info("[FILE] {} | Tamaño: {} bytes | Última modif.: {}",
                                p.getFileName(),
                                Files.size(p),
                                sdf.format(Files.getLastModifiedTime(p).toMillis()));
                    }
                } catch (IOException e) {
                    log.error("Error de lectura de {}: {}", p.getFileName(), e.getMessage());
                }
            });
        } catch (IOException e) {
            log.error("Error al mostrar contenido: {}", e.getMessage());
        }
    }

    private static void crearFichero(Path directorio) throws IOException {
        log.info("Introduce el nombre del fichero a crear: ");
        String nombre = sc.nextLine();
        Path fichero = directorio.resolve(nombre);

        try {
            if (Files.exists(fichero)) {
                log.warn("El fichero ya existe.");

            } else {
                log.info("Introduce el contenido del fichero: ");
                String contenido = sc.nextLine();
                Files.writeString(fichero, contenido);
                log.info("Fichero creado.");
            }
        } catch (IOException e) {
            log.error("Error al crear el fichero: {}", e.getMessage());
        }


    }
    private static void cambiarDirectorio(Path directorio) {

        log.info("Introduce la ruta del nuevo directorio: ");
        String ruta = sc.nextLine();
        directorio = Paths.get(ruta);
        log.info("Directorio cambiado a: {}", directorio.toAbsolutePath());
    }
}
