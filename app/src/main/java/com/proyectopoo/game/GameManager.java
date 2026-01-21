package com.proyectopoo.game;

import com.proyectopoo.core.*;
import com.proyectopoo.team.Equipo;
import com.proyectopoo.util.RandomUtils;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * GameManager.
 * Controla el flujo del juego, turnos, rondas y condiciones de victoria.
 */
public class GameManager {
    private Equipo equipo1;
    private Equipo equipo2;
    private int rondaActual;
    private static final int MAX_RONDAS = 15;
    private Scanner scanner;

    public GameManager() {
        this.rondaActual = 0;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicializa los equipos y comienza el juego.
     */
    public void iniciarJuego() {
        System.out.println("=== INICIANDO JUEGO DE ROL POR TURNOS ===");
        crearEquipos();

        while (rondaActual < MAX_RONDAS && !juegoTerminado()) {
            jugarRonda();
        }

        mostrarResultadoFinal();
        scanner.close();
    }

    private void crearEquipos() {
        equipo1 = new Equipo("Equipo 1");
        generarPersonajes(equipo1); // 2 Guerreros, 1 Mago, 1 Místico

        equipo2 = new Equipo("Equipo 2");
        generarPersonajes(equipo2);

        System.out.println("Equipos creados exitosamente.");
    }

    private void generarPersonajes(Equipo equipo) {
        String sufijo = " (" + equipo.getNombre() + ")";
        equipo.agregarPersonaje(new Guerrero("Guerrero 1" + sufijo));
        equipo.agregarPersonaje(new Guerrero("Guerrero 2" + sufijo));
        equipo.agregarPersonaje(new Mago("Mago" + sufijo));
        equipo.agregarPersonaje(new Mistico("Místico" + sufijo));
    }

    private boolean juegoTerminado() {
        return equipo1.estaDerrotado() || equipo2.estaDerrotado();
    }

    private void jugarRonda() {
        rondaActual++;
        System.out.println("\n--- RONDA " + rondaActual + " ---");

        List<Personaje> vivos1 = equipo1.obtenerPersonajesVivos();
        List<Personaje> vivos2 = equipo2.obtenerPersonajesVivos();

        int size = Math.max(vivos1.size(), vivos2.size());

        // Alternar turnos: P1 de E1, P1 de E2, P2 de E1, P2 de E2...
        for (int i = 0; i < size; i++) {
            if (i < vivos1.size())
                procesarTurno(vivos1.get(i), equipo2);
            if (juegoTerminado())
                break; // Verificar si termina a mitad de ronda

            if (i < vivos2.size())
                procesarTurno(vivos2.get(i), equipo1);
            if (juegoTerminado())
                break;
        }

        // Fin de ronda: limpieza
        equipo1.getPersonajes().forEach(Personaje::finalizarRonda);
        equipo2.getPersonajes().forEach(Personaje::finalizarRonda);
    }

    private void procesarTurno(Personaje actor, Equipo equipoEnemigo) {
        if (!actor.estaVivo())
            return; // Por si murió durante esta misma ronda

        // Resetear estado del turno anterior (como bonos temporales)
        actor.resetearEstadoTurno();

        System.out.println("\n>>> Turno de: " + actor.getNombre());

        // Decisión: ¿Atacar o Estrategia?
        // Simulación: 50% probabilidad
        // Para Místico, pediremos input si elige estrategia
        boolean usarEstrategia = RandomUtils.probabilidad(0.5);

        if (usarEstrategia) {
            manejarEstrategia(actor);
        } else {
            System.out.println(actor.getNombre() + " decide realizar un ataque normal.");
        }

        // Si la estrategia fue un buff (Guerrero/Místico), ahora atacamos.
        // Si fue una curación (Mago), quizás pierde el turno de ataque?
        // El requerimiento dice "usarEstrategia(): aumenta la vida...".
        // Normalmente en RPG es Acción: Atacar O Habilidad.
        // PERO Guerrer dice: "Duplica ataque SOLO durante ese turno". Implica que DEBE
        // atacar para aprovecharlo.
        // Místico: "Incrementa temporalmente su ataque...". Implica ataque.
        // Mago: "Aumenta vida...". Es una acción completa.

        // Lógica corregida:
        // Guerrero/Místico: Buff -> Luego Atacan.
        // Mago: Heal -> Fin de turno (no ataca).

        if (actor instanceof Mago && usarEstrategia) {
            // Ya se ejecutó la estrategia de curación
            // No ataca
        } else {
            // Guerrero, Místico (o Mago que no usó estrategia) atacan
            List<Personaje> objetivos = equipoEnemigo.obtenerPersonajesVivos();
            if (!objetivos.isEmpty()) {
                // Elegir objetivo aleatorio
                Personaje objetivo = objetivos.get(RandomUtils.generarInt(0, objetivos.size() - 1));
                actor.realizarAtaque(objetivo);
            }
        }
    }

    private void manejarEstrategia(Personaje actor) {
        if (actor instanceof Mistico) {
            // Simular input de usuario o pedirlo realmente
            // Como es "Mostrar resultados por consola", pediremos input real para Místico
            System.out.print("Ingrese número (1-6) para la apuesta de " + actor.getNombre() + ": ");
            int apuesta = 1;
            try {
                if (scanner.hasNextInt()) {
                    apuesta = scanner.nextInt();
                } else {
                    scanner.next(); // Limpiar buffer
                }
            } catch (Exception e) {
                // Error silencioso en demo
            }
            ((Mistico) actor).setApuesta(apuesta);
        }
        actor.usarEstrategia();
    }

    private void mostrarResultadoFinal() {
        System.out.println("\n=== FIN DEL JUEGO ===");
        if (equipo1.estaDerrotado() && equipo2.estaDerrotado()) {
            System.out.println("EMPATE TÉCNICO (Ambos murieron simultáneamente, raro pero posible).");
        } else if (equipo2.estaDerrotado()) {
            System.out.println("GANADOR: " + equipo1.getNombre() + " por aniquilación.");
        } else if (equipo1.estaDerrotado()) {
            System.out.println("GANADOR: " + equipo2.getNombre() + " por aniquilación.");
        } else {
            // Decisión por vida total
            int vida1 = equipo1.vidaTotal();
            int vida2 = equipo2.vidaTotal();
            System.out.println("Límite de rondas alcanzado.");
            System.out.println("Vida " + equipo1.getNombre() + ": " + vida1);
            System.out.println("Vida " + equipo2.getNombre() + ": " + vida2);

            if (vida1 > vida2) {
                System.out.println("GANADOR: " + equipo1.getNombre() + " por mayor vitalidad.");
            } else if (vida2 > vida1) {
                System.out.println("GANADOR: " + equipo2.getNombre() + " por mayor vitalidad.");
            } else {
                System.out.println("EMPATE TOTAL EN VIDAS.");
            }
        }
    }
}
