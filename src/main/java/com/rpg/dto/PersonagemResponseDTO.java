package com.rpg.dto;

import com.rpg.model.Personagem;

public class PersonagemResponseDTO {
    private Long id;
    private String nome;
    private String profissao;
    private int vida;
    private AtributosDTO atributos;

    public PersonagemResponseDTO(Personagem personagem) {
        this.id = personagem.getId();
        this.nome = personagem.getNome();
        this.profissao = personagem.getProfissao() != null ? personagem.getProfissao().toString() : null;
        this.vida = personagem.getVida();
        if (personagem.getAtributos() != null) {
            this.atributos = new AtributosDTO(
                personagem.getAtributos().getForca(),
                personagem.getAtributos().getInteligencia(),
                personagem.getAtributos().getDestreza()
            );
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public AtributosDTO getAtributos() {
        return atributos;
    }

    public void setAtributos(AtributosDTO atributos) {
        this.atributos = atributos;
    }
}
