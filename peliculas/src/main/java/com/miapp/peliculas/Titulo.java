/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapp.peliculas;

/**
 * Representa un título genérico dentro del sistema.
 * Un título es simplemente un contenido con un nombre,
 * y sirve como clase base para películas y series.
 */
public class Titulo {

    /** Nombre del título tal y como aparece en la plataforma. */
    private String nombre;

    /**
     * Crea un nuevo título con el nombre especificado.
     */
    public Titulo(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el nombre del título.
     *
     * @return nombre del título
     */
    public String getNombre() {
        return nombre;
    }
}


