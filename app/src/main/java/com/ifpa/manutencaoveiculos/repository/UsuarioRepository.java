package com.ifpa.manutencaoveiculos.repository;

import com.ifpa.manutencaoveiculos.database.ConexaoMySQL;
import com.ifpa.manutencaoveiculos.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioRepository {

    public boolean cadastrar(Usuario u) throws Exception {
        String sql = "INSERT INTO Usuario (nome, email, senha, tel) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getSenha());
            stmt.setString(4, u.getTel());
            return stmt.executeUpdate() > 0;
        }
    }

    public Usuario autenticar(String email, String senha) throws Exception {
        String sql = "SELECT id_user, nome, email, tel FROM Usuario WHERE email = ? AND senha = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setIdUser(rs.getInt("id_user"));
                    u.setNome(rs.getString("nome"));
                    u.setEmail(rs.getString("email"));
                    u.setTel(rs.getString("tel"));
                    return u;
                }
            }
        }
        return null;
    }
}