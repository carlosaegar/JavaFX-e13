package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TextField direccion = new TextField();
        Label mensaje = new Label();
        Button boton = new Button("Confirmar");

        boton.setOnAction(event -> mensaje.setText("Dirección confirmada: " + direccion.getText()));

        VBox vbox = new VBox(10, new Label("Dirección:"), direccion, boton, mensaje);
        stage.setScene(new Scene(vbox, 300, 200));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}