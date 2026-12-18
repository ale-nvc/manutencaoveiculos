package com.ifpa.manutencaoveiculos.model;

public class ItemManutencao {
    private int idItem;
    private int quantidade;
    private double valorUnitario;
    private int garantiaMeses;
    private Integer proximaKmPrevista;
    private String proximaDataPrevista; // Formato YYYY-MM-DD
    private int fkManutencaoIdManutencao;
    private int fkServicoPecaIdServico;
    private String nomeServicoAuxiliar; // Facilita exibição sem quebra da Lei de Demeter

    public double calcularSubtotal() {
        return quantidade * valorUnitario;
    }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }
    public int getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(int garantiaMeses) { this.garantiaMeses = garantiaMeses; }
    public Integer getProximaKmPrevista() { return proximaKmPrevista; }
    public void setProximaKmPrevista(Integer proximaKmPrevista) { this.proximaKmPrevista = proximaKmPrevista; }
    public String getProximaDataPrevista() { return proximaDataPrevista; }
    public void setProximaDataPrevista(String proximaDataPrevista) { this.proximaDataPrevista = proximaDataPrevista; }
    public int getFkManutencaoIdManutencao() { return fkManutencaoIdManutencao; }
    public void setFkManutencaoIdManutencao(int fkManutencaoIdManutencao) { this.fkManutencaoIdManutencao = fkManutencaoIdManutencao; }
    public int getFkServicoPecaIdServico() { return fkServicoPecaIdServico; }
    public void setFkServicoPecaIdServico(int fkServicoPecaIdServico) { this.fkServicoPecaIdServico = fkServicoPecaIdServico; }
    public String getNomeServicoAuxiliar() { return nomeServicoAuxiliar; }
    public void setNomeServicoAuxiliar(String nomeServicoAuxiliar) { this.nomeServicoAuxiliar = nomeServicoAuxiliar; }
}