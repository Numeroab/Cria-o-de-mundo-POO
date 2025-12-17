package com.rpg.dto;

public class PersonagemDTO {
    private String nome;
    private String profissao; // "GUERREIRO", "MAGO", "ARQUEIRO"
    private AtributosDTO atributos;

    public PersonagemDTO() {
    }

    public PersonagemDTO(String nome, String profissao, AtributosDTO atributos) {
        this.nome = nome;
        this.profissao = profissao;
        this.atributos = atributos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public AtributosDTO getAtributos() {
        return atributos;
    }

    public void setAtributos(AtributosDTO atributos) {
        this.atributos = atributos;
    }
}
