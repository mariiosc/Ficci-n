/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapp.peliculas;

/**
 * Representa una serie dentro de la plataforma.
 * Una serie está formada por varias temporadas,
 * cada una con un número determinado de capítulos y duraciones.
 * Hereda el nombre desde la clase Titulo.
 */
public class Serie extends Titulo {

    /** Cantidad total de temporadas que tiene la serie. */
    private int numeroTemporadas;

    /** Número de capítulos que contiene cada temporada. */
    private int[] capitulosPorTemporada;

    /** Duración en minutos de cada episodio. */
    private int[] duracionEpisodios;

    /**
     * Crea una nueva serie con sus características principales.
     */
    public Serie(String nombre, int numeroTemporadas, int[] capitulosPorTemporada, int[] duracionEpisodios) {
        super(nombre);
        this.numeroTemporadas = numeroTemporadas;
        this.capitulosPorTemporada = capitulosPorTemporada;
        this.duracionEpisodios = duracionEpisodios;
    }

    /**
     * Calcula la duración total de la serie sumando la duración
     * de todos los episodios existentes.
     *
     * @return duración total de la serie en minutos
     */
    public int calcularDuracionTotal() {
        int total = 0;
        for (int duracion : duracionEpisodios) {
            total += duracion;
        }
        return total;
    }
}

