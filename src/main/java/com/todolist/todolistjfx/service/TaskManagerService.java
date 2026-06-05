package com.todolist.todolistjfx.service;

import com.todolist.todolistjfx.database.Conexao;
import com.todolist.todolistjfx.model.TaskManager;
import com.todolist.todolistjfx.repository.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TaskManagerService implements Repository<TaskManager> {
    @Override
    public void salvar(TaskManager taskManager) {
        String sql =  "INSERT INTO tarefa(titulo, descricao, concluido) VALUES(?, ?, ?)";

        try (
                Connection connection = Conexao.obterConexao();
                PreparedStatement ps = connection.prepareStatement(sql);
                )
            {

            ps.setString(1, taskManager.getTitulo());
            ps.setString(2, taskManager.getDescricao());
            ps.setBoolean(3, taskManager.isConcluido());
            ps.execute();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void remover(Long id) {

        String sql = "DELETE FROM tarefa WHERE id = ?";

        try (
                Connection connection = Conexao.obterConexao();
                PreparedStatement ps = connection.prepareStatement(sql);
                ){
            ps.setLong(1, id);
            ps.execute();
        } catch (Exception e) {
            System.out.println("Erro ao apagar tarefa: " + e.getMessage());
        }
    }

    @Override
    public List<TaskManager> listarTodos() {

        List<TaskManager> tarefasLista = new ArrayList<>();

        String sql = "SELECT * FROM tarefa";

        try (
                Connection connection = Conexao.obterConexao();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                ){

            while (rs.next()) {
                TaskManager tarefa = new TaskManager();

                tarefa.setId(rs.getLong("id"));
                tarefa.setTitulo(rs.getString("titulo"));
                tarefa.setDescricao(rs.getString("descricao"));
                tarefa.setConcluido(rs.getBoolean("concluido"));

                tarefasLista.add(tarefa);
            }
        } catch (Exception e) {
            System.out.println("Erro ao Listar tarefas: " + e.getMessage());
        }

        return tarefasLista;
    }

    @Override
    public TaskManager buscarPorId(Long id) {

        TaskManager tarefa = null;

        String sql = "SELECT * FROM tarefa WHERE id = ?";

        try (
                Connection connection = Conexao.obterConexao();
                PreparedStatement ps = connection.prepareStatement(sql);

                ){
            ps.setLong(1, id);


            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    tarefa = new TaskManager();
                    tarefa.setId(rs.getLong("id"));
                    tarefa.setTitulo(rs.getString("titulo"));
                    tarefa.setDescricao(rs.getString("descricao"));
                    tarefa.setConcluido(rs.getBoolean("concluido"));
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao buscar tarefa por ID: " + e.getMessage());
        }
        return tarefa;
    }

    public void editar(TaskManager tarefa, Long id) {

        String sql = "UPDATE tarefa SET titulo=?, descricao=?, concluido=? WHERE id=?";

        try (
                Connection connection = Conexao.obterConexao();
                PreparedStatement ps = connection.prepareStatement(sql);
                ){
            ps.setString(1, tarefa.getTitulo());
            ps.setString(2, tarefa.getDescricao());
            ps.setBoolean(3, tarefa.isConcluido());
            ps.setLong(4, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("ERRO " + e.getMessage());
        }
    }
}
