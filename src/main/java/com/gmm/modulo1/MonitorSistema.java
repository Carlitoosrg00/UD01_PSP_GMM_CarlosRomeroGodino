package com.gmm.modulo1;

public class MonitorSistema {

    public void mostrarInformacion() {

        System.out.println("\n===== INFORMACION DEL SISTEMA =====");

        System.out.println("Sistema operativo: "
                + System.getProperty("os.name"));

        System.out.println("Version SO: "
                + System.getProperty("os.version"));

        System.out.println("Arquitectura: "
                + System.getProperty("os.arch"));

        System.out.println("Version Java: "
                + System.getProperty("java.version"));

        System.out.println("Directorio actual: "
                + System.getProperty("user.dir"));

        System.out.println("Directorio usuario: "
                + System.getProperty("user.home"));

        System.out.println("Directorio temporal: "
                + System.getProperty("java.io.tmpdir"));

        Runtime runtime = Runtime.getRuntime();

        System.out.println("\n===== JVM =====");

        System.out.println("Procesadores: "
                + runtime.availableProcessors());

        System.out.println("Memoria total JVM: "
                + runtime.totalMemory() / 1024 / 1024
                + " MB");

        System.out.println("Memoria libre JVM: "
                + runtime.freeMemory() / 1024 / 1024
                + " MB");

        System.out.println("Memoria maxima JVM: "
                + runtime.maxMemory() / 1024 / 1024
                + " MB");

        System.out.println("\n===== VARIABLES DE ENTORNO =====");

        // PATH
        System.out.println("PATH: "
                + System.getenv("PATH"));

        // JAVA_HOME
        System.out.println("JAVA_HOME: "
                + System.getenv("JAVA_HOME"));

        // TEMP
        System.out.println("TEMP: "
                + System.getenv("TEMP"));

        // HOME
        System.out.println("HOME: "
                + System.getenv("HOME"));

        System.out.println("\n===== COMPATIBILIDAD =====");

        String sistema
                = System.getProperty("os.name").toLowerCase();

        if (sistema.contains("win")) {

            System.out.println("Sistema Windows soportado.");

        } else if (sistema.contains("linux")) {

            System.out.println("Sistema Linux soportado.");

        } else {

            System.out.println(
                    "Sistema operativo no soportado.");
        }
    }
}
