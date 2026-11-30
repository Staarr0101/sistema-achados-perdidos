package br.edu.achadosperdidos.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ObjetoDAO {

    private long obterOuCriarLocal(Connection con, String nome) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT id FROM local WHERE LOWER(nome) = LOWER(?) LIMIT 1")) {
            ps.setString(1, nome.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id");
            }
        }

        try (PreparedStatement ps = con.prepareStatement(
                "INSERT INTO local (nome, descricao) VALUES (?, ?) RETURNING id")) {
            ps.setString(1, nome.trim());
            ps.setString(2, "Local registrado pelo sistema");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong(1);
            }
        }

        throw new SQLException("Falha ao registrar local.");
    }

    public long inserir(String tipo, String descricao, String categoria, String local)
            throws SQLException {

        try (Connection con = Conexao.conectar()) {
            con.setAutoCommit(false);

            try {
                long localId = obterOuCriarLocal(con, local);
                long objetoId;

                String tipoBanco = tipo.equalsIgnoreCase("Perdido")
                        ? "PERDIDO" : "ENCONTRADO";

                String status = tipo.equalsIgnoreCase("Perdido")
                        ? "ABERTO" : "LOCALIZADO";

                String sql = "INSERT INTO objeto " +
                        "(tipo, descricao, categoria, marca, cor, status, data_registro) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, tipoBanco);
                    ps.setString(2, descricao.trim());
                    ps.setString(3, categoria.trim());
                    ps.setString(4, "");
                    ps.setString(5, "");
                    ps.setString(6, status);
                    ps.setDate(7, Date.valueOf(LocalDate.now()));

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("ID do objeto não foi gerado.");
                        }
                        objetoId = rs.getLong("id");
                    }
                }

                String tabela = tipoBanco.equals("PERDIDO")
                        ? "objeto_perdido" : "objeto_encontrado";

                String colunaData = tipoBanco.equals("PERDIDO")
                        ? "data_perda" : "data_encontro";

                String sqlDetalhe = "INSERT INTO " + tabela +
                        " (objeto_id, pessoa_id, local_id, " + colunaData +
                        ") VALUES (?, 1, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sqlDetalhe)) {
                    ps.setLong(1, objetoId);
                    ps.setLong(2, localId);
                    ps.setDate(3, Date.valueOf(LocalDate.now()));
                    ps.executeUpdate();
                }

                con.commit();
                return objetoId;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public List<Object[]> listar() throws SQLException {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT o.id, o.tipo, o.descricao, o.categoria, " +
                "COALESCE(l.nome, '') AS local_nome " +
                "FROM objeto o " +
                "LEFT JOIN objeto_perdido op ON op.objeto_id = o.id " +
                "LEFT JOIN objeto_encontrado oe ON oe.objeto_id = o.id " +
                "LEFT JOIN local l ON l.id = COALESCE(op.local_id, oe.local_id) " +
                "ORDER BY o.id DESC";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tipo = rs.getString("tipo").equals("PERDIDO")
                        ? "Perdido" : "Encontrado";

                lista.add(new Object[]{
                    tipo,
                    rs.getString("descricao"),
                    rs.getString("categoria"),
                    rs.getString("local_nome"),
                    rs.getLong("id")
                });
            }
        }

        return lista;
    }

    public void excluir(long id) throws SQLException {
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM objeto WHERE id = ?")) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}