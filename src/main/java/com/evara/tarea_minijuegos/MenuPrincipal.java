package com.evara.tarea_minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuPrincipal extends Application {
    private Scene scene;

    private Label lblMenu;

    private Button bt1;
    private Button bt2;
    private Button bt3;
    private Button bt4;

    @Override
    public void start(Stage stage) throws IOException {
        BorderPane root = new BorderPane();

        lblMenu = new Label("Menú principal");

        bt1 = new Button("Contador de clicks");
        bt2 = new Button("Calculadora de dos números");
        bt3 = new Button("Piedra, papel o tijera");
        bt4 = new Button("Quiz");

        bt1.setOnAction(e -> abrir(new ContadorDeClicks(), stage));
        bt2.setOnAction(e -> abrir(new CalculadoraDeDosNumeros(), stage));
        bt3.setOnAction(e -> abrir(new PiedraPapelOTijera(), stage));
        bt4.setOnAction(e -> abrir(new Quiz(), stage));

        VBox botones = new VBox(10, bt1, bt2, bt3, bt4);
        botones.setAlignment(Pos.CENTER);

        BorderPane.setAlignment(lblMenu, Pos.CENTER);
        BorderPane.setMargin(lblMenu, new Insets(50, 0, 0, 0));

        root.setTop(lblMenu);
        root.setCenter(botones);

        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    private void abrir(Application juego, Stage stage) {
        try {
            juego.start(stage);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}