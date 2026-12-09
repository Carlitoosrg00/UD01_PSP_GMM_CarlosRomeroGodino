package com.gmm.modulo6;

import java.util.Arrays;

public class AnalizadorBernstein {

    /**
     * Método principal del módulo.
     */
    public void mostrarMenu() {

        // Mostrar título
        System.out.println(
                "\n===== ANALISIS DE BERNSTEIN ====="
        );

        // Crear primera tarea
        Tarea t1 = new Tarea(
                // Nombre de la tarea
                "T1",
                // Variables leídas
                Arrays.asList("A"),
                // Variables escritas
                Arrays.asList("B")
        );

        // Crear segunda tarea
        Tarea t2 = new Tarea(
                // Nombre de la tarea
                "T2",
                // Variables leídas
                Arrays.asList("C"),
                // Variables escritas
                Arrays.asList("D")
        );

        // Analizar dependencias
        analizarDependencia(
                t1,
                t2
        );
    }

    /**
     * Comprueba si dos tareas pueden ejecutarse en paralelo.
     *
     * @param t1 tarea 1
     * @param t2 tarea 2
     */
    private void analizarDependencia(
            Tarea t1,
            Tarea t2) {

        // Suponemos inicialmente
        // que son compatibles
        boolean compatible = true;

        // Revisar variables escritas por T1
        for (String escritura
                : t1.getEscrituras()) {

            // Comprobar conflicto escritura-lectura
            if (t2.getLecturas()
                    .contains(escritura)) {

                compatible = false;
            }

            // Comprobar conflicto escritura-escritura
            if (t2.getEscrituras()
                    .contains(escritura)) {

                compatible = false;
            }
        }

        // Revisar variables escritas por T2
        for (String escritura
                : t2.getEscrituras()) {

            // Comprobar conflicto lectura-escritura
            if (t1.getLecturas()
                    .contains(escritura)) {

                compatible = false;
            }
        }

        // Mostrar información de la tarea 1
        System.out.println(
                "Tarea 1: "
                + t1.getNombre()
        );

        // Mostrar lecturas de T1
        System.out.println(
                "Lecturas: "
                + t1.getLecturas()
        );

        // Mostrar escrituras de T1
        System.out.println(
                "Escrituras: "
                + t1.getEscrituras()
        );

        // Línea en blanco
        System.out.println();

        // Mostrar información de la tarea 2
        System.out.println(
                "Tarea 2: "
                + t2.getNombre()
        );

        // Mostrar lecturas de T2
        System.out.println(
                "Lecturas: "
                + t2.getLecturas()
        );

        // Mostrar escrituras de T2
        System.out.println(
                "Escrituras: "
                + t2.getEscrituras()
        );

        // Línea en blanco
        System.out.println();

        // Mostrar resultado del análisis
        if (compatible) {

            System.out.println(
                    "Las tareas pueden ejecutarse en paralelo."
            );

        } else {

            System.out.println(
                    "Las tareas NO pueden ejecutarse en paralelo."
            );
        }

        // Mostrar matriz de compatibilidad
        System.out.println(
                "\n===== MATRIZ DE COMPATIBILIDAD ====="
        );

        System.out.println(
                "       T1      T2"
        );

        if (compatible) {

            System.out.println(
                    "T1     X      SI"
            );

            System.out.println(
                    "T2     SI     X"
            );

        } else {

            System.out.println(
                    "T1     X      NO"
            );

            System.out.println(
                    "T2     NO     X"
            );
        }

        // Mostrar grafo de dependencias
        System.out.println(
                "\n===== GRAFO DE DEPENDENCIAS ====="
        );

        if (compatible) {

            System.out.println(
                    "T1      T2"
            );

            System.out.println(
                    "Sin dependencias."
            );

        } else {

            System.out.println(
                    "T1 -----> T2"
            );
        }
    }
}
