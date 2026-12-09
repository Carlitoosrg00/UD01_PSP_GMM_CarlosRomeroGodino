package com.gmm.modulo2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class EjecutorComandos {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú del módulo.
     */
    public void mostrarMenu() {

        int opcion;

        do {

            System.out.println("\n===== EJECUTOR DE COMANDOS =====");

            System.out.println("[1] Listar archivos");
            System.out.println("[2] Mostrar informacion de red");
            System.out.println("[3] Mostrar hostname");
            System.out.println("[4] Mostrar version de Java");
            System.out.println("[0] Volver");

            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    listarArchivos();
                    break;

                case 2:
                    mostrarRed();
                    break;

                case 3:
                    mostrarHostname();
                    break;

                case 4:
                    mostrarVersionJava();
                    break;

                case 0:
                    System.out.println("Volviendo...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);
    }

    /**
     * Lista archivos del directorio actual.
     */
    private void listarArchivos() {

        ejecutarComando(
                "cmd",
                "/c",
                "dir"
        );
    }

    /**
     * Muestra configuración de red.
     */
    private void mostrarRed() {

        ejecutarComando(
                "cmd",
                "/c",
                "ipconfig"
        );
    }

    /**
     * Muestra nombre del equipo.
     */
    private void mostrarHostname() {

        ejecutarComando("hostname");
    }

    /**
     * Muestra versión de Java.
     */
    private void mostrarVersionJava() {

        ejecutarComando(
                "java",
                "-version"
        );
    }

    /**
     * Ejecuta un comando y muestra su salida.
     */
    private void ejecutarComando(String... comando) {

        try {

            ProcessBuilder pb =
                    new ProcessBuilder(comando);

            pb.redirectErrorStream(true);

            Process proceso = pb.start();

            BufferedReader lector =
                    new BufferedReader(
                            new InputStreamReader(
                                    proceso.getInputStream()
                            )
                    );

            String linea;

            while ((linea = lector.readLine()) != null) {

                System.out.println(linea);
            }

            proceso.waitFor();

        } catch (Exception e) {

            System.out.println(
                    "Error al ejecutar comando: "
                    + e.getMessage()
            );
        }
    }
}