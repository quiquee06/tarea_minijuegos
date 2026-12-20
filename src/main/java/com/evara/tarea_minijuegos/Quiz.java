package com.evara.tarea_minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Quiz extends Application {
    private Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        VBox root = new VBox(20);

        Label titulo = new Label("Quiz");
        Label descripcion = new Label("Responde a 5 preguntas");
        Button iniciar = new Button("Iniciar juego");

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(titulo, descripcion, iniciar);

        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}