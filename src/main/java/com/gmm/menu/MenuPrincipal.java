package com.gmm.menu;

import com.gmm.modulo1.MonitorSistema;
import java.util.Scanner;
import com.gmm.modulo2.EjecutorComandos;
import com.gmm.modulo3.ControlProcesos;
import com.gmm.modulo4.GestorLogs;
import com.gmm.modulo5.Lanzador;
import com.gmm.modulo6.AnalizadorBernstein;
import com.gmm.modulo7.SimuladorCPU;

public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("GMM-JAVA | GESTOR MULTIPROCESO");
            System.out.println("======================================");

            System.out.println("Sistema operativo: "
                    + System.getProperty("os.name"));

            System.out.println("Version de Java: "
                    + System.getProperty("java.version"));

            System.out.println("Procesadores disponibles: "
                    + Runtime.getRuntime().availableProcessors());

            System.out.println("======================================");

            System.out.println("[1] Informacion del sistema");
            System.out.println("[2] Ejecutor de comandos");
            System.out.println("[3] Control de procesos");
            System.out.println("[4] Gestion de logs");
            System.out.println("[5] Procesamiento paralelo");
            System.out.println("[6] Bernstein");
            System.out.println("[7] Planificacion CPU");
            System.out.println("[0] Salir");

            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    MonitorSistema monitor = new MonitorSistema();
                    monitor.mostrarInformacion();

                    break;

                case 2:

                    EjecutorComandos ejecutor
                            = new EjecutorComandos();

                    ejecutor.mostrarMenu();

                    break;

                case 3:

                    ControlProcesos control
                            = new ControlProcesos();

                    control.mostrarMenu();

                    break;

                case 4:

                    GestorLogs gestor = new GestorLogs();
                    gestor.mostrarMenu();

                    break;

                case 5:

                    Lanzador lanzador = new Lanzador();
                    lanzador.mostrarMenu();

                    break;

                case 6:

                    AnalizadorBernstein analizador
                            = new AnalizadorBernstein();

                    analizador.mostrarMenu();

                    break;

                case 7:

                    SimuladorCPU simulador
                            = new SimuladorCPU();

                    simulador.mostrarMenu();

                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }
}
