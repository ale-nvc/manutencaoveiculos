package com.ifpa.manutencaoveiculos.model;

public class Oficina {
    private int idOficina;
    private String nome;
    private String cnpj;
    private String endereco;
    private String especialidade;
    private String telefone;

    public Oficina() {}

    public Oficina(String nome, String cnpj, String endereco, String especialidade, String telefone) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.especialidade = especialidade;
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return idOficina == 0 ? nome : nome + " (" + especialidade + ")";
    }

    public int getIdOficina() { return idOficina; }
    public void setIdOficina(int idOficina) { this.idOficina = idOficina; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}