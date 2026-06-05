package com.todolist.todolistjfx.database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseIniciar {

    public static void iniciar() {
        try (
                Connection connection = Conexao.obterConexaoSemBanco();
                Statement statement = connection.createStatement();
                ) {
                statement.executeUpdate(
                        "CREATE DATABASE IF NOT EXISTS taskmanager"
                );
                System.out.println("Banco verificado.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (
                Connection connection = Conexao.obterConexao();
                Statement statement = connection.createStatement();
                ) {
                statement.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS tarefa (
                                            id INT AUTO_INCREMENT PRIMARY KEY,
                                            titulo VARCHAR(100) NOT NULL,
                                            descricao VARCHAR(255),
                                            concluido BOOLEAN NOT NULL DEFAULT FALSE
                                        )
                        """
                );
                System.out.println("Tabela verificada.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
