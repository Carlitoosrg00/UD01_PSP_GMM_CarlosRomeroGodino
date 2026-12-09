package com.gmm.modulo7;

// Importar listas
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del algoritmo Round Robin.
 */
public class RoundRobin {

    // Quantum utilizado por el planificador
    private static final int QUANTUM = 2;

    /**
     * Ejecuta la simulación Round Robin.
     *
     * @param procesos lista de procesos
     */
    public void ejecutar(List<ProcesoCPU> procesos) {

        // Mostrar título
        System.out.println(
                "\n===== ROUND ROBIN ====="
        );

        // Mostrar quantum utilizado
        System.out.println(
                "Quantum = " + QUANTUM
        );

        // Crear array para almacenar tiempo restante
        int[] restante = new int[procesos.size()];

        // Copiar ráfagas originales
        for (int i = 0; i < procesos.size(); i++) {

            restante[i]
                    = procesos.get(i).getRafaga();
        }

        // Tiempo actual del sistema
        int tiempo = 0;

        // Mostrar diagrama de Gantt
        System.out.print("Gantt: ");

        // Indicar si quedan procesos pendientes
        boolean terminado;

        do {

            // Suponer inicialmente que todo ha terminado
            terminado = true;

            // Recorrer procesos
            for (int i = 0; i < procesos.size(); i++) {

                // Si aún queda trabajo
                if (restante[i] > 0) {

                    // Todavía hay procesos pendientes
                    terminado = false;

                    // Mostrar proceso ejecutándose
                    System.out.print(
                            "| "
                            + procesos.get(i).getNombre()
                            + " "
                    );

                    // Si la ráfaga restante es mayor que el quantum
                    if (restante[i] > QUANTUM) {

                        // Consumir un quantum
                        tiempo += QUANTUM;

                        // Reducir tiempo restante
                        restante[i] -= QUANTUM;

                    } else {

                        // Ejecutar lo que queda
                        tiempo += restante[i];

                        // Tiempo de retorno
                        procesos.get(i).setRetorno(
                                tiempo
                        );

                        // Tiempo de espera
                        procesos.get(i).setEspera(
                                tiempo
                                - procesos.get(i).getRafaga()
                        );

                        // Marcar como finalizado
                        restante[i] = 0;
                    }
                }
            }

        } while (!terminado);

        // Cerrar Gantt
        System.out.println("|");

        // Variables para medias
        double totalEspera = 0;
        double totalRetorno = 0;

        // Mostrar métricas
        for (ProcesoCPU proceso : procesos) {

            System.out.println(
                    proceso
            );

            totalEspera
                    += proceso.getEspera();

            totalRetorno
                    += proceso.getRetorno();
        }

        // Mostrar media de espera
        System.out.println(
                "\nTiempo medio de espera: "
                + (totalEspera / procesos.size())
        );

        // Mostrar media de retorno
        System.out.println(
                "Tiempo medio de retorno: "
                + (totalRetorno / procesos.size())
        );
    }
}
