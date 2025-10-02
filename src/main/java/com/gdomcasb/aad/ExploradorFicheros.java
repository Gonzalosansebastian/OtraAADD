package com.gdomcasb.aad;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class ExploradorFicheros {
    private static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) throws IOException {

        while (true) {
        log.info("Introduce la ruta de un directorio");
        String ruta = sc.nextLine();

        File directorio = new File(ruta);

        if (!directorio.exists() || !directorio.isDirectory()) {
            log.error("La ruta introducida no es un directorio válido.");
            continue;
        }

        int opcion;
        do {


            log.info("\n--- Menú ---");
            log.info("1. Crear un nuevo fichero");
            log.info("2. Mover un fichero");
            log.info("3. Borrar un fichero");
            log.info("4. Mostrar contenido del directorio");
            log.info ("5. Volver (cambiar directorio)");
            log.info("6. Salir");
            log.info("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> crearFichero(directorio);
                case 2 -> moverFichero(directorio);
                case 3 -> borrarFichero(directorio);
                case 4 -> mostrarContenido(directorio);
                case 5 -> log.info("Cambiando directorio...");
                case 6 ->{
                        log.info("Saliendo...");
                        System.exit(0);
                }
                default -> log.warn("Opción no válida.");
            }


        }   while (opcion != 5);
    }
    }
    private static void borrarFichero(File directorio) {
        log.info("Introduce el nombre del fichero a borrar: ");
        String nombre = sc.nextLine();
        File fichero = new File(directorio, nombre);
        if (fichero.exists()) {
            fichero.delete();
            log.info("Fichero borrado.");
        } else {
            log.warn("El fichero no existe.");
        }
    }
    private static void moverFichero(File directorio) {
        log.info("Introduce el nombre del fichero a mover: ");
        String nombre = sc.nextLine();
        File fichero = new File(directorio,nombre);
        try {
            if (fichero.exists()) {
                log.info("Introduce la nueva ruta: ");
                String nuevaRuta = sc.nextLine();
                File destino = new File(nuevaRuta, fichero.getName());

                if (fichero.renameTo(destino)) {
                    log.info("Fichero movido.");
                } else {
                    log.error("No se pudo mover el fichero. Puede que la ruta destino no exista o haya permisos insuficientes.");
                }
            } else {
                log.warn("El fichero no existe.");
            }
        } catch (Exception e) {
            log.error("Error al mover el fichero: {}", e.getMessage());
        }
    }
    private static void mostrarContenido(File directorio) {
        log.info("\nContenido de: {}", directorio.getAbsolutePath());

        File[] archivos = directorio.listFiles();
        if (archivos == null || archivos.length == 0) {
            log.info("El directorio está vacío.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        // recibir los archivos y mostrarlos por pantalla
        for (File f : archivos) {
            if (f.isDirectory()) {
                log.info("[DIR]  {}", f.getName());
                //mostrar contenido del directorio
            } else if (f.isFile()) {
                log.info("[FILE] {} | Tamaño: {} bytes | Última modif.: {}",
                        f.getName(),
                        f.length(),
                        sdf.format(f.lastModified()));
            }
        }
    }
    private static void crearFichero(File directorio) throws IOException {
        log.info("Introduce el nombre del fichero a crear: ");
        String nombre = sc.nextLine();
        File fichero = new File(directorio, nombre);
        if (fichero.exists()) {
            log.warn("El fichero ya existe.");
        } else {
            log.info("Introduce el contenido del fichero: ");
            String contenido = sc.nextLine();
            //introducir contenido en el fichero
            try (FileWriter writer = new FileWriter(fichero)){
                writer.write(contenido);
            }
            //crear el fichero
            fichero.createNewFile();
            log.info("Fichero creado.");
        }
    }



}
