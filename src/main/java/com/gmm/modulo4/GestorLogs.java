package com.gmm.modulo4;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;


public class GestorLogs {

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {

        int opcion;

        // Repetir menú hasta elegir salir
        do {

            // Mostrar título
            System.out.println(
                    "\n===== GESTION DE LOGS ====="
            );

            // Mostrar opciones disponibles
            System.out.println(
                    "[1] Capturar salida"
            );

            System.out.println(
                    "[2] Guardar salida en fichero"
            );

            System.out.println(
                    "[0] Volver"
            );

            // Solicitar una opción
            System.out.print(
                    "Seleccione una opcion: "
            );

            // Leer opción elegida
            opcion = scanner.nextInt();

            // Evaluar opción seleccionada
            switch (opcion) {

                case 1:

                    // Capturar salida del proceso
                    capturarSalida();

                    break;

                case 2:

                    // Guardar salida en log
                    guardarLog();

                    break;

                case 0:

                    // Volver al menú principal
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
     * Captura y muestra por pantalla la salida producida por un proceso.
     */
    
    private void capturarSalida() {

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

            // Crear lector para leer la salida
            BufferedReader lector
                    = new BufferedReader(
                            new InputStreamReader(
                                    proceso.getInputStream()
                            )
                    );

            // Variable que almacenará cada línea
            String linea;

            // Leer todas las líneas del proceso
            while ((linea = lector.readLine()) != null) {

                // Mostrar línea por pantalla
                System.out.println(linea);
            }

            // Esperar a que termine el proceso
            proceso.waitFor();

        } catch (Exception e) {

            // Mostrar error producido
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    /**
     * Guarda la salida del proceso en un fichero de log.
     */
    private void guardarLog() {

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

            // Crear lector para obtener la salida
            BufferedReader lector
                    = new BufferedReader(
                            new InputStreamReader(
                                    proceso.getInputStream()
                            )
                    );

            // Crear escritor para el fichero log
            PrintWriter escritor
                    = new PrintWriter(
                            new FileWriter(
                                    "log.txt"
                            )
                    );

            // Variable auxiliar para guardar líneas
            String linea;

            // Leer toda la salida generada
            while ((linea = lector.readLine()) != null) {

                // Escribir línea en el fichero
                escritor.println(linea);
            }

            // Cerrar el fichero
            escritor.close();

            // Esperar finalización del proceso
            proceso.waitFor();

            // Confirmar guardado
            System.out.println(
                    "Log guardado en log.txt"
            );

        } catch (Exception e) {

            // Mostrar error en caso de excepción
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}
