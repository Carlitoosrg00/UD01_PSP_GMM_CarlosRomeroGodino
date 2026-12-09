package com.gmm.modulo6;

import java.util.List;

/**
 * Representa una tarea del análisis Bernstein.
 */
public class Tarea {

    private String nombre;
    private List<String> lecturas;
    private List<String> escrituras;

    public Tarea(String nombre,
                 List<String> lecturas,
                 List<String> escrituras) {

        this.nombre = nombre;
        this.lecturas = lecturas;
        this.escrituras = escrituras;
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getLecturas() {
        return lecturas;
    }

    public List<String> getEscrituras() {
        return escrituras;
    }
}