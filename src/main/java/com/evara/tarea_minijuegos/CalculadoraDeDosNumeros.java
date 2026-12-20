package com.evara.tarea_minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculadoraDeDosNumeros extends Application {
    private Scene scene;

    private TextField resultado;

    @Override
    public void start(Stage stage) throws Exception {
        VBox root = new VBox(20);

        GridPane entradas = new GridPane();
        entradas.setHgap(10);
        entradas.setVgap(10);
        entradas.setAlignment(Pos.CENTER);
        entradas.add(new Label("Número 1:"), 0, 0);
        entradas.add(new TextField(), 1, 0);
        entradas.add(new Label("Número 2:"), 0, 1);
        entradas.add(new TextField(), 1, 1);

        HBox operaciones = new HBox(10);

        operaciones.setAlignment(Pos.CENTER);
        operaciones.getChildren().addAll(
                new Button("+"),
                new Button("-"),
                new Button("x"),
                new Button("/")
        );

        resultado = new TextField();
        resultado.setEditable(false);

        HBox cajaResultado = new HBox(10);

        cajaResultado.setAlignment(Pos.CENTER);
        cajaResultado.getChildren().addAll(new Label("Resultado:"), resultado);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(entradas, operaciones, cajaResultado);

        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}
