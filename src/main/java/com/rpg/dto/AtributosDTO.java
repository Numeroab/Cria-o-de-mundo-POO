package com.rpg.dto;

public class AtributosDTO {
    private int forca;
    private int inteligencia;
    private int destreza;

    public AtributosDTO() {
    }

    public AtributosDTO(int forca, int inteligencia, int destreza) {
        this.forca = forca;
        this.inteligencia = inteligencia;
        this.destreza = destreza;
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
