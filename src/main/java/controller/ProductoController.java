package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Accesorio;
import model.Alimento;
import model.Producto;

import java.sql.*;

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

    public ObservableList<Producto> listarProductos(){
        ObservableList<Producto> lista = FXCollections.observableArrayList();

        try(Connection con = DatabaseConnection.getConnection()){

            String sql = "select * from productos";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                String categoria = rs.getString("categoria");
                if(categoria.equals("Alimento")){
                    Alimento alimento = new Alimento(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("especie"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getDouble("peso_kg")
                    );

                    lista.add(alimento);

                }else if (categoria.equals("Accesorio")){
                    Accesorio accesorio = new Accesorio(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("especie"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("tamano")
                    );

                    lista.add(accesorio);
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return lista;
    }

    public boolean modificarProducto(Producto producto){
        try (Connection con = DatabaseConnection.getConnection()){

            String sql = "update productos set nombre = ?, especie = ?, precio = ?, stock = ?, categoria = ?, peso_kg = ?, tamano = ? where id = ? ";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, producto.getNombre());
            pst.setString(2, producto.getEspecie());
            pst.setInt(3, producto.getPrecio());
            pst.setInt(4, producto.getStock());
            pst.setString(5, producto.getCategoria());

            if (producto instanceof Alimento){
                Alimento alimento = (Alimento) producto;

                pst.setDouble(6, alimento.getPesoKg());
                pst.setString(7, null);
            }else if (producto instanceof Accesorio){
                Accesorio accesorio = (Accesorio) producto;

                pst.setNull(6, Types.DOUBLE);
                pst.setString(7, accesorio.getTamano());
            }else{
                return false;
            }

            pst.setInt(8,producto.getId());
            return pst.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean eliminarProducto(int id){
        try (Connection con = DatabaseConnection.getConnection()){
            String sql = "delete from productos where id = ?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    public ObservableList<Producto> filtrarPorEspecie(String especie) {

        ObservableList<Producto> lista = FXCollections.observableArrayList();

        for (Producto producto : listarProductos()) {

            if (especie.equals("Todos") ||
                    producto.getEspecie().equals(especie) ||
                    producto.getEspecie().equals("Ambos")) {

                lista.add(producto);
            }
        }

        return lista;
    }

    public boolean venderProducto(Producto producto, int cantidad){
        if(!producto.verificarStock(cantidad)){
            return false;
        }

        try(Connection con = DatabaseConnection.getConnection()){

            String sql = "update productos set stock = stock - ? where id = ? and stock >= ?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, cantidad);
            pst.setInt(2, producto.getId());
            pst.setInt(3, cantidad);

            return pst.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }


}
