package com.ifpa.manutencaoveiculos.model;

public class ServicoPeca {
    private int idServico;
    private String nomeServico;
    private String categoria;
    private Integer intervaloKmPadrao;
    private Integer intervaloMesesPadrao;

    public ServicoPeca() {}

    public ServicoPeca(String nomeServico, String categoria, Integer intervaloKmPadrao, Integer intervaloMesesPadrao) {
        this.nomeServico = nomeServico;
        this.categoria = categoria;
        this.intervaloKmPadrao = intervaloKmPadrao;
        this.intervaloMesesPadrao = intervaloMesesPadrao;
    }

    @Override
    public String toString() {
        return nomeServico + " [" + categoria + "]";
    }

    public int getIdServico() { return idServico; }
    public void setIdServico(int idServico) { this.idServico = idServico; }
    public String getNomeServico() { return nomeServico; }
    public void setNomeServico(String nomeServico) { this.nomeServico = nomeServico; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getIntervaloKmPadrao() { return intervaloKmPadrao; }
    public void setIntervaloKmPadrao(Integer intervaloKmPadrao) { this.intervaloKmPadrao = intervaloKmPadrao; }
    public Integer getIntervaloMesesPadrao() { return intervaloMesesPadrao; }
    public void setIntervaloMesesPadrao(Integer intervaloMesesPadrao) { this.intervaloMesesPadrao = intervaloMesesPadrao; }
}