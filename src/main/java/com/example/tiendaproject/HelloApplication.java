package com.example.tiendaproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import views.TiendaPrincipal;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        TiendaPrincipal vistaInicial = new TiendaPrincipal();
        vistaInicial.pantallaPrincipal(stage);

    }
}
