package com.ifpa.manutencaoveiculos.model;

public class Veiculo {
    private int idVeiculo;
    private String placa;
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private String tipoVeiculo;
    private String combustivel;
    private int quilometragemAtual;
    private int fkUsuarioIdUser;

    public Veiculo() {}

    public Veiculo(String placa, String marca, String modelo, int anoFabricacao,
                   String tipoVeiculo, String combustivel, int quilometragemAtual, int fkUsuarioIdUser) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.tipoVeiculo = tipoVeiculo;
        this.combustivel = combustivel;
        this.quilometragemAtual = quilometragemAtual;
        this.fkUsuarioIdUser = fkUsuarioIdUser;
    }

    // Lei de Demeter: método direto para exibição sem expor detalhes internos nas telas
    public String obterDescricaoResumo() {
        return marca + " " + modelo + " (" + placa + ") - " + quilometragemAtual + " km";
    }

    public int getIdVeiculo() { return idVeiculo; }
    public void setIdVeiculo(int idVeiculo) { this.idVeiculo = idVeiculo; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(int anoFabricacao) { this.anoFabricacao = anoFabricacao; }
    public String getTipoVeiculo() { return tipoVeiculo; }
    public void setTipoVeiculo(String tipoVeiculo) { this.tipoVeiculo = tipoVeiculo; }
    public String getCombustivel() { return combustivel; }
    public void setCombustivel(String combustivel) { this.combustivel = combustivel; }
    public int getQuilometragemAtual() { return quilometragemAtual; }
    public void setQuilometragemAtual(int quilometragemAtual) { this.quilometragemAtual = quilometragemAtual; }
    public int getFkUsuarioIdUser() { return fkUsuarioIdUser; }
    public void setFkUsuarioIdUser(int fkUsuarioIdUser) { this.fkUsuarioIdUser = fkUsuarioIdUser; }
}