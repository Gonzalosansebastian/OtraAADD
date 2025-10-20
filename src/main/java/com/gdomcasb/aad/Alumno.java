package com.gdomcasb.aad;

import java.io.IOException;
import java.io.RandomAccessFile;

public class Alumno {
    private int id;
    private String nombre;
    private double nota;


    public Alumno(int id, String nombre, double nota) {
        this.id = id;
        this.nombre = nombre;
        this.nota = nota;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getNota() { return nota; }


    @Override
    public String toString() {
        return String.format("ID: %d, Nombre: %s, Nota: %.2f", id, nombre, nota);
    }
}
