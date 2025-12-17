package com.rpg.dto;

public class HabilidadeDTO {
    private String nome;
    private int dano;
    private String profissao;

    public HabilidadeDTO() {
    }

    public HabilidadeDTO(String nome, int dano, String profissao) {
        this.nome = nome;
        this.dano = dano;
        this.profissao = profissao;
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
