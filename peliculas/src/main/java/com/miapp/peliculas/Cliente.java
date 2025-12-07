/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapp.peliculas;

/**
 * Representa un cliente de la plataforma.
 * Un cliente posee un nombre, una edad y un tipo de suscripción.
 * Hereda los atributos de Persona.
 */
public class Cliente extends Persona {

    /** Tipo de suscripción que tiene el cliente. */
    private TipoCliente tipo;

    /**
     * Crea un nuevo cliente con los datos especificados.
     */
    public Cliente(String nombre, int edad, TipoCliente tipo) {
        super(nombre, edad);
        this.tipo = tipo;
    }

    /**
     * Obtiene el tipo de cliente.
     *
     * @return tipo de suscripción
     */
    public TipoCliente getTipo() {
        return tipo;
    }
}

