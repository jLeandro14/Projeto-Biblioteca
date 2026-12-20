//package com.Leandro.ProjetoBiblioteca.Repository;
//
//import com.Leandro.ProjetoBiblioteca.Config.Repository;
//import com.Leandro.ProjetoBiblioteca.Model.Livro;
//
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
// @org.springframework.stereotype.Repository
//public class RepositoryLivro implements Repository<Livro> {
//
//    @Override
//    public void salvar(Livro livro) {
//        String sql = """
//        INSERT INTO livro
//        (titulo, autor, editora, dataLancamento)
//        VALUES (?, ?, ?, ?)
//        """;
//
//        try (Connection connection = ConnectionFactory.conectar()) {
//            PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
//
//            ps.setString(1, livro.getTitulo());
//            ps.setString(2, livro.getAutor());
//            ps.setString(3, livro.getEditora());
//            ps.setDate(4, Date.valueOf(livro.getDataLancamento()));
//
//            ps.executeUpdate();
//
//            try(ResultSet rs = ps.getGeneratedKeys()){
//                if (rs.next()){
//                    livro.setId(rs.getInt(1));
//            System.out.println(livro.getId());
//                }
//            }
//            System.out.println("Salvo");
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Override
//    public List<Livro> listar() {
//        String sql = """
//                Select * from livro
//                """;
//
//        List<Livro> livros = new ArrayList<>();
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//
//                Livro livro = new Livro(
//                        rs.getString("titulo"),
//                        rs.getString("autor"),
//                        rs.getString("editora"),
//                        rs.getDate("dataLancamento").toLocalDate()
//                );
//
//                livro.setId(Integer.parseInt(rs.getString("id")));
//
//                livros.add(livro);
//
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return livros;
//    }
//
//    @Override
//    public Livro buscarPorId(int id) {
//        String sql = """
//                SELECT * FROM livro
//                WHERE id = ?"""  ;
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//            ps.setInt(1,id);
//
//            ResultSet rs = ps.executeQuery();
//
//            if (rs.next()) {
//                Livro livro = new Livro(
//                        rs.getString("titulo"),
//                        rs.getString("autor"),
//                        rs.getString("editora"),
//                        rs.getDate("dataLancamento").toLocalDate()
//                );
//                livro.setId(rs.getInt("id"));
//
//                return livro;
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//        return null;
//    }
//
//    @Override
//    public boolean deletar(int id) {
//        String sql = """
//                DELETE FROM livros WHERE id = ?
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//
//            ps.setInt(1, id);
//
//            int linhasAfetadas = ps.executeUpdate();
//
//            return linhasAfetadas > 0;
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    //busca  titulo por palavra chave
//    @Override
//    public Livro buscarTitulo(String titulo) {
//        String sql = """
//                SELECT * FROM livro WHERE titulo like ?
//                """;
//
//        try (Connection connection = ConnectionFactory.conectar()){
//            PreparedStatement ps = connection.prepareStatement(sql);
//            ps.setString(1,"%" + titulo + "%");
//
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()){
//                Livro livro = new Livro(
//                        rs.getString("titulo"),
//                        rs.getString("autor"),
//                        rs.getString("editora"),
//                        rs.getDate("dataLancamento").toLocalDate()
//                );
//                livro.setId(rs.getInt("id"));
//
//                return livro;
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return null;
//    }
//
//    public boolean atualizarLivro(Livro livro){
//        StringBuilder sql = new StringBuilder("""
//                 UPDATE livro SET
//                """);
//
//        List<Object> parametros = new ArrayList<>();
//
//        if (livro != null && !livro.getTitulo().isBlank()){
//        sql.append("titulo = ?");
//        parametros.add(livro.getTitulo());
//        }
//
//        if (livro != null && !livro.getAutor().isBlank()){
//            sql.append(", autor = ?");
//            parametros.add(livro.getAutor());
//        }
//
//        if (livro != null && !livro.getEditora().isBlank()){
//            sql.append(", editora = ?");
//            parametros.add(livro.getEditora());
//        }
//
//        sql.append("WHERE id = ?");
//        parametros.add(livro.getId());
//
//        try(Connection connection = ConnectionFactory.conectar()) {
//            PreparedStatement ps = connection.prepareStatement(sql.toString());
//
//            for (int i = 0; i < parametros.size(); i++) {
//                ps.setObject(i + 1, parametros.get(i));
//            }
//
//            int linhasAfetadas = ps.executeUpdate();
//
//            return linhasAfetadas >= 1;
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//
//}
//
