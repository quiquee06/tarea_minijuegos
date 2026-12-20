package com.evara.tarea_minijuegos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class ContadorDeClicks extends Application {
    private Scene scene;

    private Label numClicks;

    private Button button;

    private int clicks;

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane root = new BorderPane();

        numClicks = new Label("Clicks: 0");

        HBox info = new HBox(numClicks);
        info.setPadding(new Insets(10));

        button = new Button("Botón");
        button.setLayoutX(280);
        button.setLayoutY(190);

        Pane zonaJuego = new Pane(button);

        button.setOnAction(e -> {
            clicks++;
            numClicks.setText("Clicks: " + clicks);
            button.setLayoutX(Math.random() * (zonaJuego.getWidth() - button.getWidth()));
            button.setLayoutY(Math.random() * (zonaJuego.getHeight() - button.getHeight()));
        });

        root.setTop(info);
        root.setCenter(zonaJuego);

        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}

