package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Config.Repository;
import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//public class RepositoryCliente implements Repository<Cliente> {
//    @Override
//    public void salvar(Cliente cliente) {
//        String sql = """
//                INSERT INTO cliente (nome, endereco, cpf, dataNascimento)
//                values (?,?,?,?)
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
//
//            ps.setString(1,cliente.getNome());
//            ps.setInt(2, cliente.getEndereco().getId());
//            ps.setString(3,cliente.getCpf());
//            ps.setDate(4, Date.valueOf(cliente.getDataNascimento()));
//
//            ps.executeUpdate();
//
//            try (ResultSet rs = ps.getGeneratedKeys()){
//                if (rs.next()){
//                    cliente.setId(rs.getInt(1));
//                }
//            }
//
//            System.out.println("Salvo");
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//
//    }
//
//    @Override
//    public List<Cliente> listar() {
//        String sql = """
//                SELECT * FROM cliente
//                """;
//
//        ArrayList<Cliente> clientes = new ArrayList();
//        RepositoryEndereco endereco = new RepositoryEndereco();
//
//        try(Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//
//            ResultSet rs = ps.executeQuery();
//
//            while(rs.next()){
//            Endereco endereco1 = endereco.buscarPorId(rs.getString("endereco"));
//
//                Cliente cliente = new Cliente(
//                        rs.getString("nome"),
//                        endereco1,
//                        rs.getString("cpf"),
//                        rs.getDate("dataNascimento").toLocalDate()
//                );
//                cliente.setId(rs.getInt("id"));
//
//                clientes.add(cliente);
//            }
//                ps.executeQuery();
//            return clientes;
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//        @Override
//        public Cliente buscarPorId(int id) {
//            String sql = """
//                    SELECT * FROM cliente
//                    WHERE id = ?""";
//
//            try (Connection connection = ConnectionFactory.conectar()) {
//                PreparedStatement ps = connection.prepareStatement(sql);
//                ps.setInt(1, id);
//                RepositoryEndereco endereco = new RepositoryEndereco();
//
//                ResultSet rs = ps.executeQuery();
//
//                if (rs.next()) {
//                    Endereco endereco1 = endereco.buscarPorId(rs.getString("endereco"));
//                    Cliente cliente = new Cliente(
//                            rs.getString("nome"),
//                            endereco1,
//                            rs.getString("cpf"),
//                            rs.getDate("dataNascimento").toLocalDate()
//                    );
//                    cliente.setId(rs.getInt("id"));
//
//                    return cliente;
//                }
//
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//            return null;
//        }
//
//    @Override
//    public boolean deletar(int id) {
//            String sql = """
//                    DELETE * FROM cliente
//                    WHERE id = ?
//                    """;
//
//            try (Connection connection = ConnectionFactory.conectar()){
//                PreparedStatement ps = connection.prepareStatement(sql);
//
//                ps.setInt(1,id);
//
//                int alteracao = ps.executeUpdate();
//
//                return alteracao > 0;
//
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
//
//
//    @Override
//    public Cliente buscarTitulo(String nome) {
//        String sql = """
//                SELECT * FROM livros WHERE titulo like %?%
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//            ps.setString(1, nome);
//            RepositoryEndereco endereco = new RepositoryEndereco();
//
//            ResultSet rs = ps.executeQuery();
//            Endereco endereco1 = endereco.buscarPorId(rs.getString("id"));
//
//            while (rs.next()){
//                Cliente cliente = new Cliente(
//                        rs.getString("nome"),
//                        endereco1,
//                        rs.getString("cpf"),
//                        rs.getDate("dataNascimento").toLocalDate()
//                );
//                cliente.setId(rs.getInt("id"));
//
//
//                return cliente;
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return null;
//    }
//
//    public boolean bucarCpf(String cpf){
//        String sql = """
//                SELECT cpf
//                FROM cliente
//                WHERE cpf = ?
//                """;
//
//        try(Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//
//            if (cpf.matches("\\d{11}")) {
//                ps.setString(1, cpf);
//            }
//            ResultSet cpfDuplicado = ps.executeQuery();
//
//            return cpfDuplicado.next();
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}