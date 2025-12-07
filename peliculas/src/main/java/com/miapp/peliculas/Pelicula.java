/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapp.peliculas;

/**
 * Representa una película dentro de la plataforma.
 * Hereda el nombre desde la clase Titulo y añade la duración.
 */
public class Pelicula extends Titulo {

    /** Duración total de la película en minutos. */
    private int duracion;

    /**
     * Crea una película indicando su nombre y duración.
     */
    public Pelicula(String nombre, int duracion) {
        super(nombre);
        this.duracion = duracion;
    }

    /**
     * Obtiene la duración de la película.
     *
     * @return duración total en minutos
     */
    public int getDuracion() {
        return duracion;
    }
}

