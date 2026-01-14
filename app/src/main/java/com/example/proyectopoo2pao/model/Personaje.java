package com.example.proyectopoo2pao.model;

public abstract class Personaje {
    protected String nombre;
    protected int vida;
    protected int ataque;
    protected int defensa;

    public Personaje(String nombre ,int vida,int ataque,int defensa){
            this.nombre = nombre;
            this.vida = vida;
            this.ataque = ataque;
            this.defensa = defensa;
    }

    public abstract void usarEstrategia(Equipo equipo);


    public void realizarAtaque(Personaje oponente){
        int danoBase = this.ataque;
        oponente.recibirAtaque(danoBase);
    }

    public void recibirAtaque(int dano) {
        int danoReal = dano - this.defensa;
        if (danoReal < 0) {
            danoReal = 0;
        }
        this.vida -= danoReal;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    // Reescribir el metodo toString para que se muestre de la forma deseada
    @Override
    public String toString() {
        return nombre +
                " [Vida=" + vida +
                ", Ataque=" + ataque +
                ", Defensa=" + defensa + "]";
    }


}
