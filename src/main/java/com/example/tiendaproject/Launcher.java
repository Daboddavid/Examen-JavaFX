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

        ProductoController controlador = new ProductoController();

        Accesorio accesorio = new Accesorio(
                0, "Cama para mascotas", "Ambos", 12990, 8, "Grande"
        );

        if (controlador.registrarProducto(accesorio)) {
            System.out.println("Producto registrado correctamente");
        } else {
            System.out.println("Error al registrar producto");
        }
    }
}

