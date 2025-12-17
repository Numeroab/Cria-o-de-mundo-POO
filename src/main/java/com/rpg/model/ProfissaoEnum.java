package com.rpg.model;

public enum ProfissaoEnum {
    GUERREIRO("Guerreiro"),
    MAGO("Mago"),
    ARQUEIRO("Arqueiro");

    private final String nome;

    ProfissaoEnum(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
