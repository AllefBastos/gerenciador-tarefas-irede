package com.todolist.todolistjfx.controller;

import com.todolist.todolistjfx.model.TaskManager;
import com.todolist.todolistjfx.service.TaskManagerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class TaskManagerController implements Initializable {



    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_editar;

    @FXML
    private Button bt_salvar;

    @FXML
    private RadioButton rb_nao;

    @FXML
    private RadioButton rb_sim;

    private ToggleGroup grupoConcluido;

    @FXML
    private TableColumn tb_concluido;

    @FXML
    private TableColumn tb_descricao;

    @FXML
    private TableColumn tb_id;

    @FXML
    private TableColumn tb_titulo;

    @FXML
    private TableView tb_view;

    @FXML
    private TextField text_descricao;

    @FXML
    private TextField text_titulo;

    private List<TaskManager> todasAsTarefas;

    private ObservableList<TaskManager> tarefasObservableList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grupoConcluido = new ToggleGroup();

        rb_sim.setToggleGroup(grupoConcluido);
        rb_nao.setToggleGroup(grupoConcluido);

        prepararListaTabela();
        ocultarBotoes();
    }

    void ocultarBotoes() {
        this.bt_editar.setVisible(false);
        this.bt_deletar.setVisible(false);
    }

    TaskManagerService taskManagerService = new TaskManagerService();

    @FXML
    void salvarTarefa(ActionEvent event) {

        TaskManager task = new TaskManager();

        if (validador()) {
            task.setTitulo(text_titulo.getText());
            task.setDescricao(text_descricao.getText());
            task.setConcluido(rb_sim.isSelected());

            taskManagerService.salvar(task);

            limpar();
            prepararListaTabela();

            System.out.println("Tarefa salva com sucesso!");
        }
    }

    void limpar() {
        text_titulo.clear();
        text_descricao.clear();
        rb_nao.setSelected(true);
    }

    void prepararListaTabela() {
        tb_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        tb_titulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        tb_descricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        tb_concluido.setCellValueFactory(new PropertyValueFactory<>("concluido"));

        todasAsTarefas = taskManagerService.listarTodos();
        tarefasObservableList = FXCollections.observableList(todasAsTarefas);

        tb_view.setItems(tarefasObservableList);

        tb_concluido.setCellFactory(column -> new TableCell<TaskManager, Boolean>() {
            @Override
            protected void updateItem(Boolean concluido, boolean empty) {
                super.updateItem(concluido, empty);

                if (empty || concluido == null) {
                    setText(null);
                    setStyle("");
                } else if (concluido) {
                    setText("✅ Concluída");
                    setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                } else {
                    setText("⏳ Pendente");
                    setStyle("-fx-text-fill: orange; -fx-font-weight: bold;");
                }
            }
        });
    }

    public boolean validador() {
        StringBuffer mensagem = new StringBuffer();

        if (text_titulo.getText().equals("")) {
            mensagem.append("O campo Título é obrigatório!");
        }

        if (mensagem.length() > 0) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("ERRO");
            alert.setContentText(mensagem.toString());
            alert.show();

            return false;
        } else {
            return true;
        }

    }

    @FXML
    void preecherCampos(MouseEvent event) {

        TaskManager tarefaSelecionada = (TaskManager) tb_view.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada != null) {
            text_titulo.setText(tarefaSelecionada.getTitulo());
            text_descricao.setText(tarefaSelecionada.getDescricao());

            if (tarefaSelecionada.isConcluido()) {
                rb_sim.setSelected(true);
            } else {
                rb_nao.setSelected(true);
            }
        }

        bt_editar.setVisible(true);
        bt_deletar.setVisible(true);
        bt_salvar.setVisible(false);
    }

    @FXML
    void editar() {

        TaskManager tarefaSelecionada = (TaskManager) tb_view.getSelectionModel().getSelectedItem();

        if (validador()) {
            tarefaSelecionada.setTitulo(text_titulo.getText());
            tarefaSelecionada.setDescricao(text_descricao.getText());
            tarefaSelecionada.setConcluido(rb_sim.isSelected());

            taskManagerService.editar(tarefaSelecionada, tarefaSelecionada.getId());


            limpar();
            prepararListaTabela();
            bt_salvar.setVisible(true);
            bt_editar.setVisible(false);
            bt_deletar.setVisible(false);
        }
    }

    @FXML
    void deletar() {

        TaskManager tarefaSelecionada = (TaskManager) tb_view.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada == null) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmação");
        alert.setHeaderText("Tem certeza que quer excluir?");

        Optional<ButtonType> resultado = alert.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK){

            taskManagerService.remover(tarefaSelecionada.getId());

            limpar();
            prepararListaTabela();

            bt_salvar.setVisible(true);
            bt_editar.setVisible(false);
            bt_deletar.setVisible(false);
        }
    }

}

