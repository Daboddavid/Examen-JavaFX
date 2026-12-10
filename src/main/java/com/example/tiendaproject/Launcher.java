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

        for (Producto producto : controlador.listarProductos()) {

            if (producto.getId() == 3) {

                int cantidad = 100;

                if (controlador.venderProducto(producto, cantidad)) {

                    System.out.println("Venta exitosa");
                    System.out.println("Total: $" + producto.calcularTotal(cantidad));

                } else {
                    System.out.println("No se pudo realizar la venta");
                }
            }
        }
    }
}

