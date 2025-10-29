package com.gdomcasb.aad.application;

import com.gdomcasb.aad.model.LogManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Slf4j
@Component

public class GestorLog {

    Scanner sc = new Scanner(System.in);
    LogManager logManager = new LogManager();
    //Usuario del sistema
    private final String user = System.getProperty("user.name");

    //Menu general que se ejecutara.
    public void ejecutar() {
        int opcion;

        do {
            log.info("\n=== GESTOR DE LOGS ===");
            log.info("1. Añadir evento");
            log.info("2. Filtrar eventos por fecha");
            log.info("3. Cambiar codificación");
            log.info("4. Salir");
            log.info("Selecciona una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    log.info("Introduce el mensaje del evento: ");
                    String mensaje = sc.nextLine();
                    //Añadir evento al log con el usuario actual del intellij
                    logManager.addEvent(user + " Añadio el siguiente mensaje: " + mensaje);
                    break;
                case 2:
                    log.info("Introduce la fecha (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();
                    logManager.filterByDate(fecha);
                    break;
                case 3:
                    String encoding = FileEncoding.chooseEncoding();
                    logManager.setEncoding(encoding);
                    log.info("Codificación establecida a: {}", encoding);
                    break;
                case 4:
                    log.info("Saliendo del programa...");
                    System.exit(0);
                    break;
                default:
                    log.info("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}


