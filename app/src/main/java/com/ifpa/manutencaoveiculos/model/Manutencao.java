package com.ifpa.manutencaoveiculos.model;

import java.util.ArrayList;
import java.util.List;

public class Manutencao {
    private int idManutencao;
    private String tipoManutencao;
    private String dataRealizacao; // Formato YYYY-MM-DD
    private int quilometragemRegistro;
    private String descricaoGeral;
    private double valorTotal;
    private String status;
    private int fkVeiculoIdVeiculo;
    private Integer fkOficinaIdOficina; // Pode ser null (cardinalidade 0,1)
    private String nomeOficinaAuxiliar;
    private List<ItemManutencao> itens = new ArrayList<>();

    public void adicionarItem(ItemManutencao item) {
        itens.add(item);
        recalcularValorTotal();
    }

    public void recalcularValorTotal() {
        double soma = 0.0;
        for (ItemManutencao item : itens) {
            soma += item.calcularSubtotal();
        }
        this.valorTotal = soma;
    }

    public int getIdManutencao() { return idManutencao; }
    public void setIdManutencao(int idManutencao) { this.idManutencao = idManutencao; }
    public String getTipoManutencao() { return tipoManutencao; }
    public void setTipoManutencao(String tipoManutencao) { this.tipoManutencao = tipoManutencao; }
    public String getDataRealizacao() { return dataRealizacao; }
    public void setDataRealizacao(String dataRealizacao) { this.dataRealizacao = dataRealizacao; }
    public int getQuilometragemRegistro() { return quilometragemRegistro; }
    public void setQuilometragemRegistro(int quilometragemRegistro) { this.quilometragemRegistro = quilometragemRegistro; }
    public String getDescricaoGeral() { return descricaoGeral; }
    public void setDescricaoGeral(String descricaoGeral) { this.descricaoGeral = descricaoGeral; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getFkVeiculoIdVeiculo() { return fkVeiculoIdVeiculo; }
    public void setFkVeiculoIdVeiculo(int fkVeiculoIdVeiculo) { this.fkVeiculoIdVeiculo = fkVeiculoIdVeiculo; }
    public Integer getFkOficinaIdOficina() { return fkOficinaIdOficina; }
    public void setFkOficinaIdOficina(Integer fkOficinaIdOficina) { this.fkOficinaIdOficina = fkOficinaIdOficina; }
    public String getNomeOficinaAuxiliar() { return nomeOficinaAuxiliar; }
    public void setNomeOficinaAuxiliar(String nomeOficinaAuxiliar) { this.nomeOficinaAuxiliar = nomeOficinaAuxiliar; }
    public List<ItemManutencao> getItens() { return itens; }
}