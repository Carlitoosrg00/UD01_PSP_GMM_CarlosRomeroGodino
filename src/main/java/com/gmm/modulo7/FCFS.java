package com.gmm.modulo7;

import java.util.List;

/**
 * Algoritmo First Come First Served.
 */
public class FCFS {

    /**
     * Ejecuta la simulación FCFS.
     *
     * @param procesos lista de procesos
     */
    public void ejecutar(
            List<ProcesoCPU> procesos) {

        // Tiempo actual del sistema
        int tiempoActual = 0;

        // Título
        System.out.println(
                "\n===== FCFS ====="
        );

        // Diagrama de Gantt
        System.out.print(
                "Gantt: "
        );

        // Recorrer procesos
        for (ProcesoCPU proceso : procesos) {

            // Calcular tiempo de espera
            proceso.setEspera(
                    tiempoActual
            );

            // Avanzar tiempo
            tiempoActual
                    += proceso.getRafaga();

            // Calcular retorno
            proceso.setRetorno(
                    tiempoActual
            );

            // Mostrar Gantt
            System.out.print(
                    "| "
                    + proceso.getNombre()
                    + " "
            );
        }

        // Cerrar Gantt
        System.out.println("|");

        // Mostrar resultados
        System.out.println();

        for (ProcesoCPU proceso : procesos) {

            System.out.println(
                    proceso
            );
        }
    }
}
