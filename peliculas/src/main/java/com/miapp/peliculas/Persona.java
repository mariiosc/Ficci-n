/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapp.peliculas;

/**
 * Representa una persona dentro del sistema.
 * Una persona posee un nombre y una edad,
 * y sirve como clase base para clientes y actores.
 */
public class Persona {

    /** Nombre completo de la persona. */
    private String nombre;

    /** Edad actual de la persona en años. */
    private int edad;

    /**
     * Crea una nueva persona con los datos proporcionados.
     */
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la edad de la persona.
     *
     * @return edad de la persona
     */
    public int getEdad() {
        return edad;
    }
}


