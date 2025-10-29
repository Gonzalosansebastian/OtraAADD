package com.gdomcasb.aad.application;

import lombok.extern.slf4j.Slf4j;

import java.util.Scanner;
@Slf4j
public class FileEncoding {


    /**
     * Metodo para elegir la codificacion del archivo de log.
     */
    public static String chooseEncoding() {
        Scanner sc = new Scanner(System.in);
        log.info("Selecciona la codificación:");
        log.info("1. UTF-8 (por defecto)");
        log.info("2. ISO-8859-1");
        log.info("Opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 2) return "ISO-8859-1";
        return "UTF-8";
    }
}
