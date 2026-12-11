package com.example.tiendaproject;

import controller.DatabaseConnection;
import controller.ProductoController;
import javafx.application.Application;
import model.Accesorio;
import model.Alimento;
import model.Producto;

import java.sql.Connection;
import java.sql.SQLException;

public class Launcher {
    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);

    }
}

