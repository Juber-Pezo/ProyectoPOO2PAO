package com.proyectopoo.util;

import java.util.Random;

/**
 * Utilidad para la generación de números aleatorios.
 * Facilita la creación de valores al azar para el juego.
 */
public class RandomUtils {
    private static final Random random = new Random();

    /**
     * Genera un número entero aleatorio entre min y max (ambos inclusivos).
     * 
     * @param min Valor mínimo.
     * @param max Valor máximo.
     * @return Número aleatorio entre min y max.
     */
    public static int generarInt(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("El mínimo no puede ser mayor que el máximo");
        }
        return random.nextInt((max - min) + 1) + min;
    }

    /**
     * Devuelve verdadero o falso basado en una probabilidad.
     * 
     * @param probabilidad Valor entre 0.0 y 1.0 (ej. 0.5 para 50%).
     * @return true si el evento ocurre, false en caso contrario.
     */
    public static boolean probabilidad(double probabilidad) {
        return random.nextDouble() < probabilidad;
    }
}
