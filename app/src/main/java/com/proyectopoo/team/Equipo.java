package com.proyectopoo.team;

import com.proyectopoo.core.Personaje;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que representa un equipo de personajes.
 * Gestiona la lista de miembros y operaciones grupales.
 */
public class Equipo {
    private String nombre;
    private List<Personaje> personajes;

    /**
     * Constructor del equipo.
     * 
     * @param nombre Nombre del equipo.
     */
    public Equipo(String nombre) {
        this.nombre = nombre;
        this.personajes = new ArrayList<>();
    }

    /**
     * Agrega un personaje al equipo.
     * 
     * @param p Personaje a agregar.
     */
    public void agregarPersonaje(Personaje p) {
        this.personajes.add(p);
        p.setEquipo(this); // Vincula el personaje con este equipo
    }

    /**
     * Calcula la vida total del equipo.
     * 
     * @return Suma de la vida actual de todos los personajes.
     */
    public int vidaTotal() {
        return personajes.stream()
                .mapToInt(Personaje::getVidaActual)
                .sum();
    }

    /**
     * Verifica si el equipo ha sido derrotado (todos muertos).
     * 
     * @return true si la vida total es 0 (o todos muertos).
     */
    public boolean estaDerrotado() {
        return obtenerPersonajesVivos().isEmpty();
    }

    /**
     * Obtiene una lista de los personajes que aún están vivos.
     * 
     * @return Lista de personajes con vida > 0.
     */
    public List<Personaje> obtenerPersonajesVivos() {
        return personajes.stream()
                .filter(Personaje::estaVivo)
                .collect(Collectors.toList());
    }

    public String getNombre() {
        return nombre;
    }

    public List<Personaje> getPersonajes() {
        return personajes;
    }

    /**
     * Método auxiliar para calcular el daño total realizado por el equipo en la
     * ronda anterior.
     * Útil para la estrategia del Místico.
     */
    public int obtenerDañoRondaAnterior() {
        return personajes.stream()
                .mapToInt(Personaje::getDañoRondaAnterior)
                .sum();
    }
}
