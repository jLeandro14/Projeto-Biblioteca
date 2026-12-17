package com.Leandro.ProjetoBiblioteca.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL =
            "jdbc:mysql://localhost:3306/biblioteca";

    private static final String USER = "root";
    private static final String PASSWORD = "sql1234";

    private ConnectionFactory(){

    };

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
