package controller;

import model.Accesorio;
import model.Alimento;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class ProductoController {

    public boolean registrarProducto(Producto producto){
        try (Connection con = DatabaseConnection.getConnection()){
            String sql = "insert into productos(nombre, especie, precio, stock, categoria, peso_kg, tamano)" +
                    "values(?,?,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1,producto.getNombre());
            pst.setString(2,producto.getEspecie());
            pst.setInt(3,producto.getPrecio());
            pst.setInt(4,producto.getStock());

            if (producto instanceof Alimento){
                Alimento alimento = (Alimento) producto;

                pst.setString(5,"Alimento");
                pst.setDouble(6, alimento.getPesoKg());
                pst.setString(7,null);
            } else if (producto instanceof Accesorio){
                Accesorio accesorio = (Accesorio) producto;

                pst.setString(5, "Accesorio");
                pst.setNull(6, Types.DOUBLE );
                pst.setString(7, accesorio.getTamano());
            }else{
                return false;
            }
            pst.executeUpdate();
            return true;
        }catch(SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

}
