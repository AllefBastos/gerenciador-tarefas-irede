package com.todolist.todolistjfx.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "taskmanager";
    private static final String USER = "root";
    private static final String PASSWORD = "QEM159357XT$";

    public static Connection obterConexao() throws SQLException {

        String URL = String.format(
                "jdbc:mysql://%s:%s/%s", HOST, PORT, DATABASE
        );

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Connection obterConexaoSemBanco() throws SQLException {
        String URL = String.format(
                "jdbc:mysql://%s:%s", HOST, PORT
        );
        return DriverManager.getConnection(URL, USER, PASSWORD);
    };
}
