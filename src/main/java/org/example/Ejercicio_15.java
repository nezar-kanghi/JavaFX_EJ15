package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Ejercicio_15 extends Application {

    @Override
    public void start(Stage stage) {

        Button btn = new Button("Púlsame");

        // setOnAction define qué pasa cuando se pulsa el botón
        btn.setOnAction(event -> {
            System.out.println("¡Botón pulsado!");
        });

        VBox layout = new VBox(btn);
        Scene scene = new Scene(layout, 200, 100);
        stage.setTitle("Ejercicio 15");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}