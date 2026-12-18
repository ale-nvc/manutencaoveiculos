package com.ifpa.manutencaoveiculos.repository;

import com.ifpa.manutencaoveiculos.database.ConexaoMySQL;
import com.ifpa.manutencaoveiculos.model.ItemManutencao;
import com.ifpa.manutencaoveiculos.model.Manutencao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ManutencaoRepository {

    public boolean registrarManutencaoCompleta(Manutencao m) throws Exception {
        String sqlManut = "INSERT INTO Manutencao (tipo_manutencao, data_realizacao, quilometragem_registro, descricao_geral, valor_total, status, fk_Veiculo_id_veiculo, fk_Oficina_id_oficina) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlItem = "INSERT INTO Item_Manutencao (quantidade, valor_unitario, garantia_meses, proxima_km_prevista, proxima_data_prevista, fk_Manutencao_id_manutencao, fk_Servico_Peca_id_servico) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlAtualizaKm = "UPDATE Veiculo SET quilometragem_atual = GREATEST(quilometragem_atual, ?) WHERE id_veiculo = ?";

        Connection conn = null;
        try {
            conn = ConexaoMySQL.conectar();
            conn.setAutoCommit(false);

            int idManutencaoGerado = 0;
            try (PreparedStatement stmtM = conn.prepareStatement(sqlManut, Statement.RETURN_GENERATED_KEYS)) {
                stmtM.setString(1, m.getTipoManutencao());
                stmtM.setString(2, m.getDataRealizacao());
                stmtM.setInt(3, m.getQuilometragemRegistro());
                stmtM.setString(4, m.getDescricaoGeral());
                stmtM.setDouble(5, m.getValorTotal());
                stmtM.setString(6, m.getStatus());
                stmtM.setInt(7, m.getFkVeiculoIdVeiculo());

                if (m.getFkOficinaIdOficina() != null && m.getFkOficinaIdOficina() > 0) {
                    stmtM.setInt(8, m.getFkOficinaIdOficina());
                } else {
                    stmtM.setNull(8, Types.INTEGER);
                }

                stmtM.executeUpdate();
                try (ResultSet rsKeys = stmtM.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        idManutencaoGerado = rsKeys.getInt(1);
                    }
                }
            }

            try (PreparedStatement stmtI = conn.prepareStatement(sqlItem)) {
                for (ItemManutencao item : m.getItens()) {
                    stmtI.setInt(1, item.getQuantidade());
                    stmtI.setDouble(2, item.getValorUnitario());
                    stmtI.setInt(3, item.getGarantiaMeses());

                    if (item.getProximaKmPrevista() != null) stmtI.setInt(4, item.getProximaKmPrevista());
                    else stmtI.setNull(4, Types.INTEGER);

                    if (item.getProximaDataPrevista() != null) stmtI.setString(5, item.getProximaDataPrevista());
                    else stmtI.setNull(5, Types.DATE);

                    stmtI.setInt(6, idManutencaoGerado);
                    stmtI.setInt(7, item.getFkServicoPecaIdServico());
                    stmtI.addBatch();
                }
                stmtI.executeBatch();
            }

            try (PreparedStatement stmtKm = conn.prepareStatement(sqlAtualizaKm)) {
                stmtKm.setInt(1, m.getQuilometragemRegistro());
                stmtKm.setInt(2, m.getFkVeiculoIdVeiculo());
                stmtKm.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (Exception e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }

    public List<String> listarHistoricoDetalhadoPorVeiculo(int idVeiculo) throws Exception {
        List<String> historico = new ArrayList<>();
        String sql = "SELECT m.id_manutencao, m.tipo_manutencao, m.data_realizacao, m.quilometragem_registro, "
                + "m.valor_total, m.status, COALESCE(o.nome, 'Conta própria') AS oficina_nome "
                + "FROM Manutencao m "
                + "LEFT JOIN Oficina o ON m.fk_Oficina_id_oficina = o.id_oficina "
                + "WHERE m.fk_Veiculo_id_veiculo = ? ORDER BY m.data_realizacao DESC, m.id_manutencao DESC";

        String sqlItens = "SELECT sp.nome_servico, im.quantidade, im.valor_unitario, im.proxima_km_prevista, im.proxima_data_prevista "
                + "FROM Item_Manutencao im "
                + "INNER JOIN Servico_Peca sp ON im.fk_Servico_Peca_id_servico = sp.id_servico "
                + "WHERE im.fk_Manutencao_id_manutencao = ?";

        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVeiculo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idManut = rs.getInt("id_manutencao");
                    StringBuilder sb = new StringBuilder();
                    sb.append(rs.getString("tipo_manutencao").toUpperCase())
                            .append(" | Data: ").append(rs.getString("data_realizacao"))
                            .append(" | ").append(rs.getInt("quilometragem_registro")).append(" km\n")
                            .append("Oficina: ").append(rs.getString("oficina_nome"))
                            .append(" | Status: ").append(rs.getString("status")).append("\n")
                            .append(String.format("Total: R$ %.2f\nItens:", rs.getDouble("valor_total")));

                    try (PreparedStatement stmtI = conn.prepareStatement(sqlItens)) {
                        stmtI.setInt(1, idManut);
                        try (ResultSet rsI = stmtI.executeQuery()) {
                            while (rsI.next()) {
                                sb.append("\n • ").append(rsI.getString("nome_servico"))
                                        .append(" (").append(rsI.getInt("quantidade")).append("x)");
                                int proxKm = rsI.getInt("proxima_km_prevista");
                                if (!rsI.wasNull()) sb.append(" -> Próx. KM: ").append(proxKm);
                                String proxData = rsI.getString("proxima_data_prevista");
                                if (proxData != null) sb.append(" | Próx. Data: ").append(proxData);
                            }
                        }
                    }
                    historico.add(sb.toString());
                }
            }
        }
        return historico;
    }
}