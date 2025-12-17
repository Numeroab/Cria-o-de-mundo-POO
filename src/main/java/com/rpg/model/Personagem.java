package com.rpg.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private ProfissaoEnum profissao;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "atributos_id")
    private Atributos atributos;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> inventario;

    private int vida = 10;

    public Personagem() {
    }

    public Personagem(String nome, ProfissaoEnum profissao, Atributos atributos) {
        this.nome = nome;
        this.profissao = profissao;
        this.atributos = atributos;
        this.vida = 10;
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

    public ProfissaoEnum getProfissao() {
        return profissao;
    }

    public void setProfissao(ProfissaoEnum profissao) {
        this.profissao = profissao;
    }

    public Atributos getAtributos() {
        return atributos;
    }

    public void setAtributos(Atributos atributos) {
        this.atributos = atributos;
    }

    public List<Item> getInventario() {
        return inventario;
    }

    public void setInventario(List<Item> inventario) {
        this.inventario = inventario;
    }

    public void adicionarItem(Item item) {
        if (inventario != null) {
            inventario.add(item);
        }
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = Math.max(0, vida);
    }

    public void tomarDano(int dano) {
        this.vida = Math.max(0, this.vida - dano);
    }

    public boolean estaMorto() {
        return this.vida <= 0;
    }
}
