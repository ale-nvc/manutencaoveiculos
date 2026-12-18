package com.ifpa.manutencaoveiculos.repository;

import com.ifpa.manutencaoveiculos.database.ConexaoMySQL;
import com.ifpa.manutencaoveiculos.model.Veiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VeiculoRepository {

    public boolean inserir(Veiculo v) throws Exception {
        String sql = "INSERT INTO Veiculo (placa, marca, modelo, ano_fabricacao, tipo_veiculo, combustivel, quilometragem_atual, fk_Usuario_id_user) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getPlaca());
            stmt.setString(2, v.getMarca());
            stmt.setString(3, v.getModelo());
            stmt.setInt(4, v.getAnoFabricacao());
            stmt.setString(5, v.getTipoVeiculo());
            stmt.setString(6, v.getCombustivel());
            stmt.setInt(7, v.getQuilometragemAtual());
            stmt.setInt(8, v.getFkUsuarioIdUser());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Veiculo> listarPorUsuario(int idUsuario) throws Exception {
        List<Veiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Veiculo WHERE fk_Usuario_id_user = ? ORDER BY id_veiculo DESC";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Veiculo v = new Veiculo();
                    v.setIdVeiculo(rs.getInt("id_veiculo"));
                    v.setPlaca(rs.getString("placa"));
                    v.setMarca(rs.getString("marca"));
                    v.setModelo(rs.getString("modelo"));
                    v.setAnoFabricacao(rs.getInt("ano_fabricacao"));
                    v.setTipoVeiculo(rs.getString("tipo_veiculo"));
                    v.setCombustivel(rs.getString("combustivel"));
                    v.setQuilometragemAtual(rs.getInt("quilometragem_atual"));
                    v.setFkUsuarioIdUser(rs.getInt("fk_Usuario_id_user"));
                    lista.add(v);
                }
            }
        }
        return lista;
    }
}