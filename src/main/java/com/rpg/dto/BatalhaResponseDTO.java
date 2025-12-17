package com.rpg.dto;

public class BatalhaResponseDTO {
    private Long batalhaId;
    private int turnoAtual;
    private int vidaPersonagem;
    private int vidaInimigo;
    private String mensagem;
    private boolean terminada;
    private String resultado;

    public BatalhaResponseDTO(Long batalhaId, int turnoAtual, int vidaPersonagem, int vidaInimigo, String mensagem, boolean terminada, String resultado) {
        this.batalhaId = batalhaId;
        this.turnoAtual = turnoAtual;
        this.vidaPersonagem = vidaPersonagem;
        this.vidaInimigo = vidaInimigo;
        this.mensagem = mensagem;
        this.terminada = terminada;
        this.resultado = resultado;
    }

    public Long getBatalhaId() {
        return batalhaId;
    }

    public void setBatalhaId(Long batalhaId) {
        this.batalhaId = batalhaId;
    }

    public int getTurnoAtual() {
        return turnoAtual;
    }

    public void setTurnoAtual(int turnoAtual) {
        this.turnoAtual = turnoAtual;
    }

    public int getVidaPersonagem() {
        return vidaPersonagem;
    }

    public void setVidaPersonagem(int vidaPersonagem) {
        this.vidaPersonagem = vidaPersonagem;
    }

    public int getVidaInimigo() {
        return vidaInimigo;
    }

    public void setVidaInimigo(int vidaInimigo) {
        this.vidaInimigo = vidaInimigo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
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
}
