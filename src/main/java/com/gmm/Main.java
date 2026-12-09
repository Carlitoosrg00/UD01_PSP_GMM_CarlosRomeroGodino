package com.gmm;

import com.gmm.menu.MenuPrincipal;

/**
 * Clase principal de la aplicación.
 */
public class Main {

    /**
     * Método de entrada del programa.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        // Crear el menú principal
        MenuPrincipal menu = new MenuPrincipal();

        // Mostrar menú
        menu.mostrarMenu();
    }
}