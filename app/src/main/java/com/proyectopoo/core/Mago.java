package com.proyectopoo.core;

import com.proyectopoo.util.RandomUtils;
import java.util.List;

/**
 * Clase Mago.
 * Estrategia: Aumenta la vida de un compañero aleatorio en un 25% de la vida
 * actual del mago.
 */
public class Mago extends Personaje {

    public Mago(String nombre) {
        // Menos vida, buen ataque (mágico no diferenciado en este core simple), baja
        // defensa
        super(nombre, 80, 25, 5);
    }

    @Override
    public void usarEstrategia() {
        if (this.equipo == null) {
            System.out.println(this.nombre + " intenta usar magia pero no tiene equipo.");
            return;
        }

        List<Personaje> aliados = this.equipo.obtenerPersonajesVivos();
        if (aliados.isEmpty()) {
            System.out.println(this.nombre + " no tiene aliados vivos para curar.");
            return;
        }

        // Selección aleatoria de compañero
        int indice = RandomUtils.generarInt(0, aliados.size() - 1);
        Personaje objetivo = aliados.get(indice);

        // Cálculo de curación: 25% de la vida actual del Mago
        int curacion = (int) (this.vidaActual * 0.25);

        System.out.println(this.nombre + " usa estrategia: ¡BENDICIÓN ARCANA! Cura a " + objetivo.getNombre());
        objetivo.curar(curacion);
    }
}
