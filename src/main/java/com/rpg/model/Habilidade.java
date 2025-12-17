package com.rpg.model;

import jakarta.persistence.*;

@Entity
public class Habilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int dano;
    private String profissao; // GUERREIRO, MAGO, ARQUEIRO

    public Habilidade() {
    }

    public Habilidade(String nome, int dano, String profissao) {
        this.nome = nome;
        this.dano = dano;
        this.profissao = profissao;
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

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }
}
