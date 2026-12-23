//package com.Leandro.ProjetoBiblioteca.Repository;
//
//import com.Leandro.ProjetoBiblioteca.Model.Endereco;
//import com.mysql.cj.protocol.x.ReusableOutputStream;
//
//import java.io.PipedReader;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class RepositoryEndereco {
//
//    public void salvar(Endereco endereco) {
//        String sql = """
//                INSERT INTO endereco (cep, logradouro, bairro, localidade
//                , complemento, numero) VALUES (?,?,?,?,?,?)
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()) {
//            PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
//
//            ps.setString(1, endereco.getCep());
//            ps.setString(2, endereco.getLogradouro());
//            ps.setString(3, endereco.getBairro());
//            ps.setString(4, endereco.getLocalidade());
//            ps.setString(5, endereco.getComplemento());
//            ps.setString(6, endereco.getNumero());
//
//            ps.executeUpdate();
//
//            try (ResultSet rs = ps.getGeneratedKeys()) {
//                if (rs.next()) {
//                    endereco.setId(rs.getInt(1));
//                }
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public Endereco buscarPorId(String id) {
//        String sql = """
//                SELECT * FROM endereco
//                WHERE id = ?
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()) {
//            PreparedStatement ps = connection.prepareStatement(sql);
//
//            ps.setString(1, id);
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                Endereco endereco = new Endereco(
//                        rs.getString("cep"),
//                        rs.getString("logradouro"),
//                        rs.getString("bairro"),
//                        rs.getString("localidade"),
//                        rs.getString("complemento"),
//                        rs.getString("numero")
//                );
//                endereco.setId(rs.getInt("id"));
//
//            return endereco;
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return null;
//    }
//
//    public boolean atualizarEndereco(Endereco endereco) {
//        StringBuilder sql = new StringBuilder("""
//                UPDATE endereco
//                SET
//                """);
//
//        List<Object> parametros = new ArrayList<>();
//
//        if (endereco != null && !endereco.getCep().isBlank() && endereco.getCep() != null) {
//            sql.append("cep = ?");
//            parametros.add(endereco.getCep());
//        }
//        if (endereco != null && !endereco.getComplemento().isBlank()) {
//            sql.append(",complemento = ?");
//            parametros.add(endereco.getComplemento());
//        }
//        if (endereco != null && !endereco.getNumero().isBlank()) {
//            sql.append(",numero = ?");
//            parametros.add(endereco.getNumero());
//        }
//        if (endereco != null && endereco.getLogradouro() != null && !endereco.getLogradouro().isBlank()) {
//            sql.append(", logradouro = ?");
//            parametros.add(endereco.getLogradouro());
//        }
//
//        if (endereco != null && endereco.getBairro() != null && !endereco.getBairro().isBlank()) {
//            sql.append(", bairro = ?");
//            parametros.add(endereco.getBairro());
//        }
//
//        if (endereco != null && endereco.getLocalidade() != null && !endereco.getLocalidade().isBlank()) {
//            sql.append(", localidade = ?");
//            parametros.add(endereco.getLocalidade());
//        }
//
//        sql.append("WHERE id = ?");
//        parametros.add(endereco.getId());
//
//        try (Connection connection = ConnectionFactory.conectar()) {
//            PreparedStatement ps = connection.prepareStatement(sql.toString());
//
//            for (int i = 0; i < parametros.size(); i++) {
//                ps.setObject(i+1, parametros.get(i));
//            }
//
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//}
