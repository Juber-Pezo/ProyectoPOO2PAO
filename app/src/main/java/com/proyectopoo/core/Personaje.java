package com.proyectopoo.core;

/**
 * Clase abstracta que representa a un personaje genérico en el juego.
 * Mantiene los atributos básicos (vida, ataque, defensa) y define la estructura
 * común.
 */
public abstract class Personaje {
    protected String nombre;
    protected int vidaMaxima;
    protected int vidaActual;
    protected int ataque;
    protected int defensa;

    // Referencia al equipo al que pertenece
    protected com.proyectopoo.team.Equipo equipo;

    // Historial de daño para estrategias (Místico)
    protected int dañoRondaActual;
    protected int dañoRondaAnterior;

    // Atributos para manejo de turnos y estrategias temporales
    protected boolean esTurnoEstrategia;
    protected int ataqueTemporal; // Para modificar el ataque durante un turno sin perder el base

    /**
     * Constructor del personaje.
     * 
     * @param nombre  Nombre del personaje.
     * @param vida    Vida inicial.
     * @param ataque  Puntos de ataque base.
     * @param defensa Puntos de defensa base.
     */
    public Personaje(String nombre, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.vidaMaxima = vida;
        this.vidaActual = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.esTurnoEstrategia = false;
        this.ataqueTemporal = 0;
        this.dañoRondaActual = 0;
        this.dañoRondaAnterior = 0;
    }

    /**
     * Método abstracto para usar la estrategia especial del personaje.
     * Cada subclase debe implementar su propia lógica.
     */
    public abstract void usarEstrategia();

    /**
     * Realiza un ataque a un enemigo.
     * 
     * @param enemigo El personaje objetivo del ataque.
     * @return El daño real infligido.
     */
    public int realizarAtaque(Personaje enemigo) {
        int ataqueFinal = this.ataque + this.ataqueTemporal;
        int daño = Math.max(0, ataqueFinal - enemigo.getDefensa());

        System.out.println(this.nombre + " ataca a " + enemigo.getNombre() +
                " con " + ataqueFinal + " de ataque (Defensa enemiga: " + enemigo.getDefensa() + ")");

        enemigo.recibirAtaque(daño);

        // Registrar daño infligido
        this.dañoRondaActual += daño;

        // Resetear bonificadores temporales después del ataque si es necesario
        // En este diseño simple, asumimos que los bonos duran el turno activo
        return daño;
    }

    /**
     * Recibe daño y reduce la vida actual.
     * 
     * @param daño Cantidad de daño a recibir.
     */
    public void recibirAtaque(int daño) {
        this.vidaActual -= daño;
        if (this.vidaActual < 0) {
            this.vidaActual = 0;
        }
        System.out.println(this.nombre + " recibe " + daño + " de daño. Vida restante: " + this.vidaActual + "/"
                + this.vidaMaxima);
    }

    /**
     * Verifica si el personaje sigue vivo.
     * 
     * @return true si la vida actual es mayor a 0.
     */
    public boolean estaVivo() {
        return this.vidaActual > 0;
    }

    /**
     * Se llama al finalizar la ronda para actualizar historiales.
     */
    public void finalizarRonda() {
        this.dañoRondaAnterior = this.dañoRondaActual;
        this.dañoRondaActual = 0;
    }

    /**
     * Resetea los estados temporales al final o inicio del turno.
     * Se debe llamar desde el GameManager.
     */
    public void resetearEstadoTurno() {
        this.ataqueTemporal = 0;
        this.esTurnoEstrategia = false;
    }

    // --- Getters y Setters ---

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setEquipo(com.proyectopoo.team.Equipo equipo) {
        this.equipo = equipo;
    }

    public com.proyectopoo.team.Equipo getEquipo() {
        return equipo;
    }

    public int getDañoRondaAnterior() {
        return dañoRondaAnterior;
    }

    public void curar(int cantidad) {
        this.vidaActual += cantidad;
        if (this.vidaActual > this.vidaMaxima) {
            this.vidaActual = this.vidaMaxima;
        }
        System.out
                .println(this.nombre + " ha sido curado por " + cantidad + " puntos. Vida actual: " + this.vidaActual);
    }

    public void setAtaqueTemporal(int bono) {
        this.ataqueTemporal = bono;
    }
}
