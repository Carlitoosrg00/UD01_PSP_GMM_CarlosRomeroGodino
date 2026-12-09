package com.gmm.modulo7;

/**
 * Clase que representa un proceso de CPU
 * para los algoritmos de planificación.
 */
public class ProcesoCPU {

    // Nombre identificativo del proceso
    private String nombre;

    // Instante en el que llega el proceso
    private int llegada;

    // Tiempo que necesita el proceso para ejecutarse
    private int rafaga;

    // Tiempo que el proceso permanece esperando
    private int espera;

    // Tiempo total desde que llega hasta que termina
    private int retorno;

    /**
     * Constructor de la clase.
     *
     * @param nombre nombre del proceso
     * @param llegada tiempo de llegada
     * @param rafaga tiempo de ejecución
     */
    public ProcesoCPU(String nombre,
                      int llegada,
                      int rafaga) {

        // Guardar nombre del proceso
        this.nombre = nombre;

        // Guardar tiempo de llegada
        this.llegada = llegada;

        // Guardar ráfaga de CPU
        this.rafaga = rafaga;

        // Inicializar tiempo de espera a 0
        this.espera = 0;

        // Inicializar tiempo de retorno a 0
        this.retorno = 0;
    }

    /**
     * Devuelve el nombre del proceso.
     *
     * @return nombre
     */
    public String getNombre() {

        return nombre;
    }

    /**
     * Devuelve el tiempo de llegada.
     *
     * @return llegada
     */
    public int getLlegada() {

        return llegada;
    }

    /**
     * Devuelve la ráfaga de CPU.
     *
     * @return ráfaga
     */
    public int getRafaga() {

        return rafaga;
    }

    /**
     * Devuelve el tiempo de espera.
     *
     * @return espera
     */
    public int getEspera() {

        return espera;
    }

    /**
     * Establece el tiempo de espera.
     *
     * @param espera nuevo tiempo de espera
     */
    public void setEspera(int espera) {

        this.espera = espera;
    }

    /**
     * Devuelve el tiempo de retorno.
     *
     * @return retorno
     */
    public int getRetorno() {

        return retorno;
    }

    /**
     * Establece el tiempo de retorno.
     *
     * @param retorno nuevo tiempo de retorno
     */
    public void setRetorno(int retorno) {

        this.retorno = retorno;
    }

    /**
     * Devuelve una representación en texto
     * del proceso y sus métricas.
     *
     * @return información del proceso
     */
    @Override
    public String toString() {

        return "Proceso: " + nombre
                + " | Llegada: " + llegada
                + " | Rafaga: " + rafaga
                + " | Espera: " + espera
                + " | Retorno: " + retorno;
    }
}