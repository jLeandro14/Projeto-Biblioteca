package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Config.Repository;
import com.Leandro.ProjetoBiblioteca.Model.AluguelLivro;
import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Model.Livro;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepositoryAluguelLivro implements Repository<AluguelLivro> {

    @Override
    public void salvar(AluguelLivro aluguelLivro) {
        String sql = """
                INSERT INTO aluguelLivro 
                (idCliente, idLivro, dataAluguel)
                 VALUES (?,?,?)
                """;
        try (Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, aluguelLivro.getIdCliente().getId());
            ps.setInt(2, aluguelLivro.getIdLivro().getId());
            ps.setDate(3, Date.valueOf(aluguelLivro.getDataAluguel()));
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()){
               aluguelLivro.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

        @Override
        public List<AluguelLivro> listar() {
            String sql = """
                    SELECT * FROM aluguelLivro
                    """;

            List<AluguelLivro> lista = new ArrayList<>();

            RepositoryLivro repositoryLivro = new RepositoryLivro();
            RepositoryCliente repositoryCliente = new RepositoryCliente();

            try (Connection connection = ConnectionFactory.conectar()){
                PreparedStatement ps = connection.prepareStatement(sql);

                ResultSet rs = ps.executeQuery();

                while (rs.next()){
                    Livro livro = repositoryLivro.buscarPorId(rs.getInt("idLivro"));
                    Cliente cliente = repositoryCliente.buscarPorId(rs.getInt("idCliente"));

                    AluguelLivro aluguelLivro = new AluguelLivro(
                            cliente,
                            livro,
                            rs.getDate("dataAluguel").toLocalDate()
                    );
                    Date dataDevolucao = rs.getDate("dataDevolucao");
                    if (dataDevolucao != null) {
                        aluguelLivro.setDataDevolucao(dataDevolucao.toLocalDate());
                    }

                    aluguelLivro.setId(rs.getInt("id"));

                    lista.add(aluguelLivro);
                }
                return lista;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

    @Override
    public AluguelLivro buscarPorId(int id) {
        String sql = """
                SELECT * FROM aluguelLivro WHERE id = ?
                """;

        RepositoryLivro repositoryLivro = new RepositoryLivro();
        RepositoryCliente repositoryCliente = new RepositoryCliente();

        try(Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()){

            Livro livro = repositoryLivro.buscarPorId(rs.getInt("idLivro"));
            Cliente cliente = repositoryCliente.buscarPorId(rs.getInt("idCliente"));

                AluguelLivro aluguelLivro = new AluguelLivro(
                cliente,
                livro,
                rs.getDate("dataAluguel").toLocalDate()
                );

                Date dataDevolucao = rs.getDate("dataDevolucao");

                if (dataDevolucao != null){
                    aluguelLivro.setDataDevolucao(dataDevolucao.toLocalDate());
                }
                aluguelLivro.setId(rs.getInt("id"));

                return aluguelLivro;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;

    }

    @Override
    public boolean deletar(int id) {
        String sql = """
                DELETE FROM aluguelLivro WHERE id = ?;
                """;

        try(Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, id);

            int linhasAfetadas = ps.executeUpdate();

            return linhasAfetadas >  0 ;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AluguelLivro buscarTitulo(String titulo) {
        String sql = """
                SELECT * FROM aluguelLivro a
                INNER JOIN livro l
                ON a.idLivro = l.id
                INNER JOIN cliente c
                ON a.idCliente = c.id
                WHERE l.titulo like ?
                """;

            RepositoryCliente repositoryCliente = new RepositoryCliente();
            RepositoryLivro repositoryLivro = new RepositoryLivro();

        try (Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1,"%"+ titulo +"%");

            ResultSet rs = ps.executeQuery();

            if (rs.next()){
            Livro livro = repositoryLivro.buscarPorId(rs.getInt("id"));
            Cliente cliente = repositoryCliente.buscarPorId(rs.getInt("id"));

            AluguelLivro aluguelLivro = new AluguelLivro(
                        cliente,
                        livro,
                        rs.getDate("dataAluguel").toLocalDate()
                );
                    aluguelLivro.setId(rs.getInt("id"));
                return aluguelLivro;
            }
        return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean devolver(AluguelLivro aluguelLivro){
        String sql = """
                UPDATE aluguellivro 
                SET dataDevolucao = ? 
                WHERE id = ?
                """;

        try(Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(aluguelLivro.dataDevolucao()));
            ps.setInt(2, aluguelLivro.getId());

            int stt = ps.executeUpdate();
            return stt >= 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean atulizarAluguel(AluguelLivro aluguelLivro){
        StringBuilder sql = new StringBuilder("""
                UPDATE aluguelLivro
                SET 
                """);

        List<Object> parametros = new ArrayList<>();

        if (aluguelLivro.getIdLivro() != null){
            sql.append("idLivro = ?");
            parametros.add(aluguelLivro.getIdLivro().getId());
        }

        if (aluguelLivro.getIdCliente() != null){
            sql.append(", idCliente = ?");
            parametros.add(aluguelLivro.getIdCliente().getId());
        }

        sql.append(" WHERE id = ?");
        parametros.add(aluguelLivro.getId());

        try (Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql.toString());

            for (int i = 0; i < parametros.size(); i++) {
                ps.setObject(i + 1, parametros.get(i));
            }
            int alterado = ps.executeUpdate();
            return alterado >= 1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}