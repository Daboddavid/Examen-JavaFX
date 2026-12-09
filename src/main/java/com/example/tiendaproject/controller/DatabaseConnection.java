package com.example.tiendaproject.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_fx";
    private static final String USER = "root";
    private static final String PASSWORD = "Informatica.26";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }

/* try(Connection con = DatabaseConnection.getConnection()){

}catch(SQLException e){
    e.printStackTrace();
}
*/

}
