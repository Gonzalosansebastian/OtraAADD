package com.gdomcasb.aad;

import java.io.IOException;
import java.io.RandomAccessFile;

public class Alumno {
    private int id;
    private String nombre;
    private double nota;

    public static final int NOMBRE_LONGITUD = 20; // longitud fija
    public static final int REGISTRO_TAM = 4 + (2 * NOMBRE_LONGITUD) + 8;
    // int (4 bytes) + nombre (20 chars * 2 bytes) + double (8 bytes)

    public Alumno(int id, String nombre, double nota) {
        this.id = id;
        this.nombre = nombre;
        this.nota = nota;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    //Métodos de lectura/escritura binaria
    public void escribir(RandomAccessFile raf) throws IOException {
        raf.writeInt(id);

        // Escribir nombre con longitud fija (rellenando espacios si hace falta con \0)
        StringBuilder sb = new StringBuilder(nombre);
        sb.setLength(NOMBRE_LONGITUD);
        raf.writeChars(sb.toString());

        raf.writeDouble(nota);
    }

    public static Alumno leer(RandomAccessFile raf) throws IOException {
        int id = raf.readInt();
        // Leer nombre con longitud fija
        char[] nombreChars = new char[NOMBRE_LONGITUD];
        for (int i = 0; i < NOMBRE_LONGITUD; i++) {
            nombreChars[i] = raf.readChar();
        }
        String nombre = new String(nombreChars).trim();

        double nota = raf.readDouble();
        return new Alumno(id, nombre, nota);
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Nombre: %s, Nota: %.2f", id, nombre, nota);
    }
}
