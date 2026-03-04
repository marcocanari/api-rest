package com.codigo.api_rest1.model;

import java.util.UUID;

// TABLAS de la BD
public class Alumno {

    private UUID id;

    private String nombre;

    private int edad;

    // se crea constructor ara crear un objeto completo
    public Alumno(UUID id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    // getter and setter
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
