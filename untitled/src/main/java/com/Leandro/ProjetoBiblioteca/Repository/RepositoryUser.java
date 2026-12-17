package com.Leandro.ProjetoBiblioteca.Repository;

import com.Leandro.ProjetoBiblioteca.Model.User;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RepositoryUser {

    public User adicionarUsuario(User user){
        String sql = """
                CREATE USER ?
                identified by ?
                """;

        try(Connection connection = ConnectionFactory.conectar()){
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, user.usuario());
            ps.setString(2, user.password());

            ps.executeQuery();
            return user;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
