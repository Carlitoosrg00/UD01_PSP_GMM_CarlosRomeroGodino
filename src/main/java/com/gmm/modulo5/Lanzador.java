package com.gmm.modulo5;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.BufferedReader;

public class Lanzador {

    private final Scanner scanner = new Scanner(System.in);


    public void mostrarMenu() {

        // Variable que almacena la opción elegida
        int opcion;

        // Repetir menú hasta que el usuario salga
        do {

            // Mostrar título
            System.out.println(
                    "\n===== PROCESAMIENTO PARALELO ====="
            );

            // Mostrar opciones
            System.out.println(
                    "[1] Crear ficheros de prueba"
            );

            System.out.println(
                    "[2] Procesar ficheros"
            );

            System.out.println(
                    "[0] Volver"
            );

            // Solicitar opción
            System.out.print(
                    "Seleccione una opcion: "
            );

            // Leer opción introducida
            opcion = scanner.nextInt();

            // Evaluar opción seleccionada
            switch (opcion) {

                case 1:

                    // Crear ficheros de prueba
                    crearFicheros();

                    break;

                case 2:

                    // Procesar los ficheros
                    procesarFicheros();

                    break;

                case 0:

                    // Volver al menú principal
                    System.out.println(
                            "Volviendo..."
                    );

                    break;

                default:

                    // Opción incorrecta
                    System.out.println(
                            "Opcion incorrecta."
                    );
            }

        } while (opcion != 0);
    }

    /**
     * Crea los ficheros de entrada.
     */
    private void crearFicheros() {

        try {

            // Crear tres ficheros de ejemplo
            for (int i = 1; i <= 3; i++) {

                // Crear escritor
                PrintWriter escritor
                        = new PrintWriter(
                                new FileWriter(
                                        "entrada"
                                        + i
                                        + ".txt"
                                )
                        );

                // Escribir contenido
                escritor.println(
                        "Esto es una prueba del fichero "
                        + i
                );

                // Cerrar fichero
                escritor.close();
            }

            // Confirmar creación
            System.out.println(
                    "Ficheros creados correctamente."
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
     * Procesa los ficheros mediante procesos hijos independientes.
     */
    private void procesarFicheros() {

        try {

            // Guardar instante inicial
            long inicio
                    = System.currentTimeMillis();

            // Array para almacenar procesos
            Process[] procesos
                    = new Process[3];

            // Lanzar tres procesos
            for (int i = 1; i <= 3; i++) {

                // Nombre del fichero de entrada
                String entrada
                        = "entrada"
                        + i
                        + ".txt";

                // Nombre del fichero de salida
                String salida
                        = "salida"
                        + i
                        + ".txt";

                // Crear ProcessBuilder
                ProcessBuilder pb
                        = new ProcessBuilder(
                                // Ejecutar Java
                                "java",
                                // Indicar classpath
                                "-cp",
                                // Classpath actual
                                System.getProperty(
                                        "java.class.path"
                                ),
                                // Clase que se ejecutará
                                "com.gmm.modulo5.ProcesadorFichero",
                                // Primer argumento
                                entrada,
                                // Segundo argumento
                                salida
                        );

                // Unir salida estándar y errores
                pb.redirectErrorStream(true);

                // Iniciar proceso
                procesos[i - 1]
                        = pb.start();
            }

            // Esperar que terminen todos
            for (Process proceso : procesos) {

                proceso.waitFor();
            }

            // Guardar instante final
            long fin
                    = System.currentTimeMillis();

            // Mostrar resultado
            System.out.println(
                    "Ficheros procesados en paralelo."
            );

            // Mostrar tiempo empleado
            System.out.println(
                    "Tiempo empleado: "
                    + (fin - inicio)
                    + " ms"
            );

        } catch (Exception e) {

            // Mostrar error
            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }
}
