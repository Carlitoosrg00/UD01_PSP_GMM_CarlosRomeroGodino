package com.gmm.modulo7;

import java.util.Comparator;
import java.util.List;

public class SJF {

    /**
     * Ejecuta la simulación SJF.
     */
    public void ejecutar(
            List<ProcesoCPU> procesos) {

        // Ordenar por ráfaga ascendente
        procesos.sort(
                Comparator.comparingInt(
                        ProcesoCPU::getRafaga
                )
        );

        // Tiempo actual
        int tiempoActual = 0;

        // Mostrar título
        System.out.println(
                "\n===== SJF ====="
        );

        // Comenzar Gantt
        System.out.print(
                "Gantt: "
        );

        // Recorrer procesos ordenados
        for (ProcesoCPU proceso : procesos) {

            // Asignar tiempo de espera
            proceso.setEspera(
                    tiempoActual
            );

            // Incrementar tiempo actual
            tiempoActual
                    += proceso.getRafaga();

            // Calcular retorno
            proceso.setRetorno(
                    tiempoActual
            );

            // Mostrar proceso en Gantt
            System.out.print(
                    "| "
                    + proceso.getNombre()
                    + " "
            );
        }

        // Cerrar Gantt
        System.out.println("|");

        // Mostrar procesos
        for (ProcesoCPU proceso : procesos) {

            System.out.println(
                    proceso
            );
        }

        // Variables auxiliares
        double totalEspera = 0;
        double totalRetorno = 0;

        // Calcular medias
        for (ProcesoCPU proceso : procesos) {

            totalEspera
                    += proceso.getEspera();

            totalRetorno
                    += proceso.getRetorno();
        }

        // Mostrar medias
        System.out.println(
                "\nTiempo medio de espera: "
                + (totalEspera / procesos.size())
        );

        System.out.println(
                "Tiempo medio de retorno: "
                + (totalRetorno / procesos.size())
        );
    }
}
