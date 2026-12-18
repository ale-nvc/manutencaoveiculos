package com.ifpa.manutencaoveiculos.model;

public class Usuario {
    private int idUser;
    private String nome;
    private String email;
    private String senha;
    private String tel;

    public Usuario() {}

    public Usuario(String nome, String email, String senha, String tel) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.tel = tel;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }
}