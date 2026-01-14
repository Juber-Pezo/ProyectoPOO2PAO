package com.example.proyectopoo2pao.model;

public class Guerrero extends Personaje {

    public Guerrero(String nombre, int vida, int ataque, int defensa) {
        super(nombre, vida, ataque, defensa);
    }

    @Override
    public void usarEstrategia(Equipo equipo) {
        // El Guerrero duplica su ataque SOLO durante este turno
        this.ataque *= 2;
    }

    /**
     * Sobrescribimos el ataque para restaurar el ataque original
     * después de realizar el daño.
     */
    @Override
    public void realizarAtaque(Personaje oponente) {
        int ataqueOriginal = this.ataque;

        // Ataque ya está duplicado por la estrategia
        super.realizarAtaque(oponente);

        // Restaurar ataque original
        this.ataque = ataqueOriginal / 2;
    }
}
