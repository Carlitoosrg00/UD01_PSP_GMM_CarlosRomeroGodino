package com.gmm.modulo5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;


public class ProcesadorFichero {

    /**
     * Método principal que recibe por argumentos el fichero de entrada y el
     * fichero de salida.
     */
    public static void main(String[] args) {

        try {

            // Comprobar que se han recibido dos argumentos
            if (args.length < 2) {

                // Mostrar mensaje de error
                System.out.println(
                        "Debe indicar fichero entrada y salida."
                );

                // Finalizar ejecución
                return;
            }

            // Obtener nombre del fichero de entrada
            String ficheroEntrada = args[0];

            // Obtener nombre del fichero de salida
            String ficheroSalida = args[1];

            // Crear lector para leer el fichero de entrada
            BufferedReader lector
                    = new BufferedReader(
                            new FileReader(ficheroEntrada)
                    );

            // Crear escritor para generar el fichero de salida
            PrintWriter escritor
                    = new PrintWriter(
                            new FileWriter(ficheroSalida)
                    );

            // Variable que almacenará cada línea leída
            String linea;

            // Leer el fichero línea a línea
            while ((linea = lector.readLine()) != null) {

                // Escribir la línea en mayúsculas
                escritor.println(
                        linea.toUpperCase()
                );
            }

            // Cerrar lector
            lector.close();

            // Cerrar escritor
            escritor.close();

            // Mostrar mensaje de éxito
            System.out.println(
                    ficheroEntrada
                    + " procesado correctamente."
            );

        } catch (Exception e) {

            // Mostrar error si ocurre alguna excepción
            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}
