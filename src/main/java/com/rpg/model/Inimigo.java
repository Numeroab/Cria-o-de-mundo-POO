package com.rpg.model;

import jakarta.persistence.*;

@Entity
public class Inimigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int vidaMaxima = 3;
    private int vidaAtual = 3;
    private int danoAutoAtaque = 1;
    private String tipo; // GOBLIN, ORC, etc

    public Inimigo() {
    }

    public Inimigo(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.vidaAtual = this.vidaMaxima;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = Math.max(0, vidaAtual);
    }

    public int getDanoAutoAtaque() {
        return danoAutoAtaque;
    }

    public void setDanoAutoAtaque(int danoAutoAtaque) {
        this.danoAutoAtaque = danoAutoAtaque;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void tomarDano(int dano) {
        this.vidaAtual = Math.max(0, this.vidaAtual - dano);
    }

    public boolean estaMorto() {
        return this.vidaAtual <= 0;
    }
}
