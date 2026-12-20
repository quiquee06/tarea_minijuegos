package com.evara.tarea_minijuegos;

import java.util.Random;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PiedraPapelOTijera extends Application {
    private Scene scene;

    private Label eleccionJugador;
    private Label eleccionMaquina;
    private Label resultado;

    private String[] opciones = {"Piedra", "Papel", "Tijera"};
    private Random random = new Random();

    @Override
    public void start(Stage stage) throws Exception {
        VBox root = new VBox(20);

        Button piedra = new Button("Piedra");
        Button papel = new Button("Papel");
        Button tijera = new Button("Tijera");

        piedra.setOnAction(e -> funcionalidad("Piedra"));
        papel.setOnAction(e -> funcionalidad("Papel"));
        tijera.setOnAction(e -> funcionalidad("Tijera"));

        HBox botones = new HBox(10);

        botones.setAlignment(Pos.CENTER);
        botones.getChildren().addAll(piedra, papel, tijera);

        eleccionJugador = new Label("Tu elección: ");
        eleccionMaquina = new Label("Máquina: ");
        resultado = new Label("Elige una opción");

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(botones, eleccionJugador, eleccionMaquina, resultado);

        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    private void funcionalidad(String jugador) {
        String maquina = opciones[random.nextInt(3)];

        eleccionJugador.setText("Tu elección: " + jugador);
        eleccionMaquina.setText("Máquina: " + maquina);

        if ((jugador.equals("Piedra") && maquina.equals("Tijera"))
                || (jugador.equals("Papel") && maquina.equals("Piedra"))
                || (jugador.equals("Tijera") && maquina.equals("Papel"))) {
            resultado.setText("¡Has ganado!");
        } else if (jugador.equals(maquina)) {
            resultado.setText("Empate");
        } else {
            resultado.setText("Has perdido");
        }
    }
}