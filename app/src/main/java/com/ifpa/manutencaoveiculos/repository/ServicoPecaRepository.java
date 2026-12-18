package com.ifpa.manutencaoveiculos.repository;

import com.ifpa.manutencaoveiculos.database.ConexaoMySQL;
import com.ifpa.manutencaoveiculos.model.ServicoPeca;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ServicoPecaRepository {

    public boolean inserir(ServicoPeca sp) throws Exception {
        String sql = "INSERT INTO Servico_Peca (nome_servico, categoria, intervalo_km_padrao, intervalo_meses_padrao) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sp.getNomeServico());
            stmt.setString(2, sp.getCategoria());
            if (sp.getIntervaloKmPadrao() != null) stmt.setInt(3, sp.getIntervaloKmPadrao());
            else stmt.setNull(3, Types.INTEGER);

            if (sp.getIntervaloMesesPadrao() != null) stmt.setInt(4, sp.getIntervaloMesesPadrao());
            else stmt.setNull(4, Types.INTEGER);

            return stmt.executeUpdate() > 0;
        }
    }

    public List<ServicoPeca> listarTodos() throws Exception {
        List<ServicoPeca> lista = new ArrayList<>();
        String sql = "SELECT * FROM Servico_Peca ORDER BY nome_servico ASC";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ServicoPeca sp = new ServicoPeca();
                sp.setIdServico(rs.getInt("id_servico"));
                sp.setNomeServico(rs.getString("nome_servico"));
                sp.setCategoria(rs.getString("categoria"));
                int km = rs.getInt("intervalo_km_padrao");
                sp.setIntervaloKmPadrao(rs.wasNull() ? null : km);
                int meses = rs.getInt("intervalo_meses_padrao");
                sp.setIntervaloMesesPadrao(rs.wasNull() ? null : meses);
                lista.add(sp);
            }
        }
        return lista;
    }
}