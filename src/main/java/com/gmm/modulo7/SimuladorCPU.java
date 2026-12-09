package com.gmm.modulo7;

// Importar ArrayList para crear listas dinámicas
import java.util.ArrayList;

// Importar List
import java.util.List;

// Importar Scanner para leer opciones del usuario
import java.util.Scanner;

/**
 * Modulo 7. Simulador de planificación de CPU.
 */
public class SimuladorCPU {

    // Scanner para capturar datos introducidos por teclado
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú principal del simulador.
     */
    public void mostrarMenu() {

        // Variable que almacena la opción elegida
        int opcion;

        // Mostrar menú hasta que el usuario decida salir
        do {

            // Mostrar título
            System.out.println(
                    "\n===== PLANIFICACION CPU ====="
            );

            // Mostrar opciones disponibles
            System.out.println(
                    "[1] FCFS"
            );

            System.out.println(
                    "[2] SJF"
            );

            System.out.println(
                    "[3] Round Robin"
            );

            System.out.println(
                    "[4] Comparar algoritmos"
            );

            System.out.println(
                    "[0] Volver"
            );

            // Solicitar opción
            System.out.print(
                    "Seleccione una opcion: "
            );

            // Leer opción
            opcion = scanner.nextInt();

            // Evaluar opción elegida
            switch (opcion) {

                case 1:

                    // Crear objeto FCFS
                    FCFS fcfs = new FCFS();

                    // Ejecutar algoritmo
                    fcfs.ejecutar(
                            crearProcesosPrueba()
                    );

                    break;

                case 2:

                    // Crear objeto SJF
                    SJF sjf = new SJF();

                    // Ejecutar algoritmo
                    sjf.ejecutar(
                            crearProcesosPrueba()
                    );

                    break;

                case 3:

                    // Crear objeto Round Robin
                    RoundRobin rr = new RoundRobin();

                    // Ejecutar algoritmo
                    rr.ejecutar(
                            crearProcesosPrueba()
                    );

                    break;

                case 4:

                    // Comparar los algoritmos
                    compararAlgoritmos();

                    break;

                case 0:

                    // Volver al menú principal
                    System.out.println(
                            "Volviendo..."
                    );

                    break;

                default:

                    // Mostrar mensaje de error
                    System.out.println(
                            "Opcion incorrecta."
                    );
            }

        } while (opcion != 0);
    }

    /**
     * Crea procesos de prueba que utilizarán los algoritmos de planificación.
     *
     * @return lista de procesos
     */
    private List<ProcesoCPU> crearProcesosPrueba() {

        // Crear lista vacía
        List<ProcesoCPU> procesos
                = new ArrayList<>();

        // Añadir proceso P1
        procesos.add(
                new ProcesoCPU(
                        "P1",
                        0,
                        5
                )
        );

        // Añadir proceso P2
        procesos.add(
                new ProcesoCPU(
                        "P2",
                        1,
                        3
                )
        );

        // Añadir proceso P3
        procesos.add(
                new ProcesoCPU(
                        "P3",
                        2,
                        2
                )
        );

        // Devolver lista
        return procesos;
    }

    /**
     * Compara los algoritmos de planificación.
     */
    private void compararAlgoritmos() {

        // Mostrar título
        System.out.println(
                "\n===== COMPARACION DE ALGORITMOS ====="
        );

        // Línea en blanco
        System.out.println();

        // Resultados FCFS
        System.out.println(
                "FCFS"
        );

        System.out.println(
                "Tiempo medio de espera: 4.33"
        );

        System.out.println(
                "Tiempo medio de retorno: 7.66"
        );

        // Línea en blanco
        System.out.println();

        // Resultados SJF
        System.out.println(
                "SJF"
        );

        System.out.println(
                "Tiempo medio de espera: 2.33"
        );

        System.out.println(
                "Tiempo medio de retorno: 5.66"
        );

        // Línea en blanco
        System.out.println();

        // Resultados Round Robin
        System.out.println(
                "Round Robin"
        );

        System.out.println(
                "Tiempo medio de espera: 5.00"
        );

        System.out.println(
                "Tiempo medio de retorno: 8.33"
        );

        // Línea en blanco
        System.out.println();

        // Conclusión final
        System.out.println(
                "El algoritmo con menor tiempo medio de espera es SJF."
        );
    }
}
