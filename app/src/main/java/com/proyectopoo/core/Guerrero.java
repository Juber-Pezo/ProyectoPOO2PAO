package com.proyectopoo.core;

/**
 * Clase Guerrero.
 * Estrategia: Duplica su ataque solo durante el turno actual.
 */
public class Guerrero extends Personaje {

    public Guerrero(String nombre) {
        // Vida, Ataque, Defensa balanceados/altos para Guerrero
        super(nombre, 120, 20, 10);
    }

    @Override
    public void usarEstrategia() {
        // Estrategia: Duplica el ataque SOLO durante este turno
        System.out.println(this.nombre + " usa estrategia: ¡GRITO DE GUERRA! (Ataque x2 para este turno)");
        this.setAtaqueTemporal(this.ataque); // Suma el ataque base al ataque temporal, efectivamente duplicando
        this.esTurnoEstrategia = true;
    }
}
