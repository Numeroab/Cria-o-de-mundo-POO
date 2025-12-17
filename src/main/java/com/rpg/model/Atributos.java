package com.rpg.model;

import jakarta.persistence.*;

@Entity
public class Atributos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int forca;
    private int inteligencia;
    private int destreza;

    public Atributos() {
    }

    public Atributos(int forca, int inteligencia, int destreza) {
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.destreza = destreza;
    }

    public void aumentarForca(int valor) {
        forca += valor;
    }

    public void aumentarInteligencia(int valor) {
        inteligencia += valor;
    }

    public void aumentarDestreza(int valor) {
        destreza += valor;
    }

    public Long getId() {
        return id;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getDestreza() {
        return destreza;
    }

    public void setDestreza(int destreza) {
        this.destreza = destreza;
    }
}
