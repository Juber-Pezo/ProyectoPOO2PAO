package com.proyectopoo;

import com.proyectopoo.game.GameManager;

/**
 * Clase principal para ejecutar la simulación en consola.
 */
public class Main {
    public static void main(String[] args) {
        GameManager game = new GameManager();
        game.iniciarJuego();
    }
}
