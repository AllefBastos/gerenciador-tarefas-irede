package com.todolist.todolistjfx;

import com.todolist.todolistjfx.database.DatabaseIniciar;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    Stage janela;

    @Override
    public void start(Stage stage) throws Exception {

        DatabaseIniciar.iniciar();

        janela = stage;
        Parent tela = FXMLLoader.load(
                getClass().getResource("telas/telaCadastroTarefa.fxml"));

        Scene scene = new Scene(tela);

        janela.setScene(scene);
        janela.show();


    }
}
