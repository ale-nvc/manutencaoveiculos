package com.ifpa.manutencaoveiculos.repository;

import com.ifpa.manutencaoveiculos.database.ConexaoMySQL;
import com.ifpa.manutencaoveiculos.model.Oficina;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class OficinaRepository {

    public boolean inserir(Oficina o) throws Exception {
        String sql = "INSERT INTO Oficina (nome, cnpj, endereco, especialidade, telefone) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, o.getNome());
            if (o.getCnpj() == null || o.getCnpj().trim().isEmpty()) {
                stmt.setNull(2, Types.VARCHAR);
            } else {
                stmt.setString(2, o.getCnpj());
            }
            stmt.setString(3, o.getEndereco());
            stmt.setString(4, o.getEspecialidade());
            stmt.setString(5, o.getTelefone());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Oficina> listarTodas() throws Exception {
        List<Oficina> lista = new ArrayList<>();
        String sql = "SELECT * FROM Oficina ORDER BY nome ASC";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Oficina o = new Oficina();
                o.setIdOficina(rs.getInt("id_oficina"));
                o.setNome(rs.getString("nome"));
                o.setCnpj(rs.getString("cnpj"));
                o.setEndereco(rs.getString("endereco"));
                o.setEspecialidade(rs.getString("especialidade"));
                o.setTelefone(rs.getString("telefone"));
                lista.add(o);
            }
        }
        return lista;
    }
}