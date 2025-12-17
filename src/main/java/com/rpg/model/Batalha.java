package com.rpg.model;

import jakarta.persistence.*;

@Entity
public class Batalha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "personagem_id")
    private Personagem personagem;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "inimigo_id")
    private Inimigo inimigo;

    private int turnoAtual = 0;
    private int vidaPersonagemAtual;
    private boolean terminada = false;
    private String resultado; // VITORIA ou DERROTA

    public Batalha() {
    }

    public Batalha(Personagem personagem, Inimigo inimigo) {
        this.personagem = personagem;
        this.inimigo = inimigo;
        this.vidaPersonagemAtual = 10; // vida fixa do personagem
    }

    public Long getId() {
        return id;
    }

    public Personagem getPersonagem() {
        return personagem;
    }

    public Inimigo getInimigo() {
        return inimigo;
    }

    public int getTurnoAtual() {
        return turnoAtual;
    }

    public void setTurnoAtual(int turnoAtual) {
        this.turnoAtual = turnoAtual;
    }

    public int getVidaPersonagemAtual() {
        return vidaPersonagemAtual;
    }

    public void setVidaPersonagemAtual(int vidaPersonagemAtual) {
        this.vidaPersonagemAtual = Math.max(0, vidaPersonagemAtual);
    }

    public boolean isTerminada() {
        return terminada;
    }

    public void setTerminada(boolean terminada) {
        this.terminada = terminada;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public void tomarDanoPersonagem(int dano) {
        this.vidaPersonagemAtual = Math.max(0, this.vidaPersonagemAtual - dano);
    }

    public boolean personagemMorto() {
        return this.vidaPersonagemAtual <= 0;
    }
}
