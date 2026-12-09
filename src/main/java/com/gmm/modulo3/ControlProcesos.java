package com.gmm.modulo3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ControlProcesos {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Proceso largo que podremos cancelar.
     */
    private Process procesoLargo;

    
    public void mostrarMenu() {

        // Variable que almacena la opción elegida
        int opcion;

        // Repetir menú hasta seleccionar salir
        do {

            // Mostrar título
            System.out.println(
                    "\n===== CONTROL DE PROCESOS ====="
            );

            // Mostrar opciones disponibles
            System.out.println(
                    "[1] Ejecutar proceso"
            );

            System.out.println(
                    "[2] Ejecutar y esperar"
            );

            System.out.println(
                    "[3] Mostrar PID"
            );

            System.out.println(
                    "[4] Iniciar proceso largo"
            );

            System.out.println(
                    "[5] Cancelar proceso largo"
            );

            System.out.println(
                    "[0] Volver"
            );

            // Solicitar una opción al usuario
            System.out.print(
                    "Seleccione una opcion: "
            );

            // Leer la opción introducida
            opcion = scanner.nextInt();

            // Evaluar opción seleccionada
            switch (opcion) {

                case 1:

                    // Lanzar proceso simple
                    ejecutarProceso();

                    break;

                case 2:

                    // Lanzar proceso y esperar
                    ejecutarYEsperar();

                    break;

                case 3:

                    // Mostrar identificador PID
                    mostrarPID();

                    break;

                case 4:

                    // Iniciar proceso largo
                    iniciarProcesoLargo();

                    break;

                case 5:

                    // Cancelar proceso largo
                    cancelarProcesoLargo();

                    break;

                case 0:

                    // Salir del módulo
                    System.out.println(
                            "Volviendo..."
                    );

                    break;

                default:

                    // Mostrar error si la opción no existe
                    System.out.println(
                            "Opcion incorrecta."
                    );
            }

        } while (opcion != 0);
    }

    /**
     * Ejecuta un proceso simple.
     */
    private void ejecutarProceso() {

        try {

            // Crear ProcessBuilder
            ProcessBuilder pb
                    = new ProcessBuilder(
                            "cmd",
                            "/c",
                            "hostname"
                    );

            // Iniciar el proceso
            Process proceso = pb.start();

            // Informar del inicio correcto
            System.out.println(
                    "Proceso iniciado correctamente."
            );

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    /**
     * Ejecuta un proceso y espera a que finalice.
     */
    private void ejecutarYEsperar() {

        try {

            // Crear ProcessBuilder
            ProcessBuilder pb
                    = new ProcessBuilder(
                            "cmd",
                            "/c",
                            "hostname"
                    );

            // Unir salida estándar y errores
            pb.redirectErrorStream(true);

            // Iniciar proceso
            Process proceso = pb.start();

            // Crear lector para la salida
            BufferedReader lector
                    = new BufferedReader(
                            new InputStreamReader(
                                    proceso.getInputStream()
                            )
                    );

            // Variable que almacenará cada línea
            String linea;

            // Leer toda la salida del proceso
            while ((linea = lector.readLine()) != null) {

                // Mostrar línea leída
                System.out.println(linea);
            }

            // Esperar a que termine el proceso
            int codigoSalida
                    = proceso.waitFor();

            // Mostrar código de salida
            System.out.println(
                    "Codigo de salida: "
                    + codigoSalida
            );

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    /**
     * Obtiene y muestra el PID del proceso lanzado.
     */
    private void mostrarPID() {

        try {

            // Crear proceso hostname
            ProcessBuilder pb
                    = new ProcessBuilder(
                            "cmd",
                            "/c",
                            "hostname"
                    );

            // Iniciar proceso
            Process proceso = pb.start();

            // Mostrar PID
            System.out.println(
                    "PID del proceso: "
                    + proceso.pid()
            );

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    /**
     * Inicia un proceso largo para poder cancelarlo después.
     */
    private void iniciarProcesoLargo() {

        try {

            // Crear proceso ping continuo
            procesoLargo
                    = new ProcessBuilder(
                            "cmd",
                            "/c",
                            "ping",
                            "google.com",
                            "-t"
                    ).start();

            // Confirmar inicio
            System.out.println(
                    "Proceso largo iniciado."
            );

            // Mostrar PID del proceso
            System.out.println(
                    "PID: "
                    + procesoLargo.pid()
            );

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    /**
     * Cancela el proceso largo si está activo.
     */
    private void cancelarProcesoLargo() {

        try {

            // Comprobar que existe el proceso
            if (procesoLargo != null
                    && procesoLargo.isAlive()) {

                // Finalizar proceso
                procesoLargo.destroy();

                // Mostrar confirmación
                System.out.println(
                        "Proceso cancelado correctamente."
                );

            } else {

                // Informar que no hay procesos activos
                System.out.println(
                        "No hay procesos activos."
                );
            }

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}
