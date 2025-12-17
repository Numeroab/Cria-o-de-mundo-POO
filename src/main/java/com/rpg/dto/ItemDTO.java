package com.rpg.dto;

public class ItemDTO {
    private String nome;

    public ItemDTO() {
    }

    public ItemDTO(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
