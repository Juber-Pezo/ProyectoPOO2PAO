package com.proyectopoo.core;

import com.proyectopoo.util.RandomUtils;

/**
 * Clase Mistico.
 * Estrategia: Apuesta un número (1-6). Si acierta, sube su ataque basado en el
 * daño del equipo en la ronda anterior.
 */
public class Mistico extends Personaje {

    private int apuesta = -1;

    public Mistico(String nombre) {
        // Equilibrado
        super(nombre, 100, 15, 8);
    }

    /**
     * Define el número por el que apuesta el jugador para este turno.
     * Debe llamarse antes de usarEstrategia().
     * 
     * @param numero Número entre 1 y 6.
     */
    public void setApuesta(int numero) {
        if (numero < 1 || numero > 6) {
            System.out.println("Número de apuesta inválido. Se usará 1 por defecto.");
            this.apuesta = 1;
        } else {
            this.apuesta = numero;
        }
    }

    @Override
    public void usarEstrategia() {
        if (this.equipo == null) {
            System.out.println(this.nombre + " medita... pero no tiene equipo para canalizar energía.");
            return;
        }

        if (this.apuesta == -1) {
            System.out.println(this.nombre + " no ha realizado una apuesta espiritual. (Falta input)");
            return;
        }

        int dado = RandomUtils.generarInt(1, 6);
        System.out.println(this.nombre + " usa estrategia: ¡CANALIZACIÓN MÍSTICA! Apuesta por " + apuesta
                + ". Resultado: " + dado);

        if (dado == apuesta) {
            int bono = this.equipo.obtenerDañoRondaAnterior();
            System.out.println("¡ACIERTO! El ataque aumenta en " + bono + " puntos temporalmente.");
            this.setAtaqueTemporal(bono);
        } else {
            System.out.println("Falló la predicción. No hay bonificación.");
        }

        // Reset apuesta para evitar reusos accidentales sin input
        this.apuesta = -1;
    }
}
