package views;

import controller.ProductoController;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;

import javax.swing.*;

public class VistaVenta {

    public void gestionarVenta (Stage stage){
        ProductoController controler = new ProductoController();
        TableView<Producto> tabla = new TableView<>();
        tabla.setItems(controler.listarProductos());

        TableColumn<Producto,Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Producto, String>colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Producto, String>colEspecie = new TableColumn<>("Especie");
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));

        TableColumn<Producto, String>colCategoria = new TableColumn<>("Categoria");
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        TableColumn<Producto, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        TableColumn<Producto,Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        tabla.getColumns().addAll(colId,colNombre,colEspecie,colCategoria,colPrecio,colStock); /// da problemas investigare que hacer aqui
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        Label lblFiltroE = new Label("Especie:");
        ComboBox<String> cbFiltro = new ComboBox<>();
        cbFiltro.getItems().addAll("Todos","Felino","Canino");
        cbFiltro.setValue("Todos");
        cbFiltro.setOnAction(event->{
            String especie = cbFiltro.getValue();
            tabla.setItems(controler.filtrarPorEspecie(especie));


        });

        HBox hbFiltro = new HBox(lblFiltroE,cbFiltro);
        hbFiltro.setSpacing(10);






        Button btnVender = new Button("Realizar venta");
        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event->{
            TiendaPrincipal volElecc = new TiendaPrincipal();
            volElecc.pantallaPrincipal(stage);



        });

        Label lblProd = new Label("Producto: ");
        Label lbldetProd = new Label("");
        HBox hbProdu = new HBox(lblProd,lbldetProd);
        hbProdu.setSpacing(10);

        Label lblPrecio = new Label("Precio: ");
        Label lbldetPre = new Label("");
        HBox hbPreci = new HBox(lblPrecio,lbldetPre);
        hbPreci.setSpacing(10);

        Label lblStock = new Label("Stock disponible: ");
        Label lbldetSto = new Label("");
        HBox hbStock = new HBox(lblStock,lbldetSto);
        hbStock.setSpacing(10);

        Label lblCantidad = new Label("Cantidad: ");
        TextField txtCantiad = new TextField();
        txtCantiad.setMinWidth(100);
        txtCantiad.setMaxWidth(100);
        HBox hbCant = new HBox(lblCantidad,txtCantiad);
        hbCant.setSpacing(10);

        Label lblTotal = new Label("Total: $");
        Label lbldetTotal = new Label();
        HBox hbTotal = new HBox(lblTotal,lbldetTotal);
        hbTotal.setSpacing(10);


        Label lblPesooTamano = new Label();
        Label lbldetPesoTam = new Label();
        HBox hbTamPes = new HBox(lblPesooTamano,lbldetPesoTam);

        lblProd.setStyle("-fx-font-weight: bold;");
        lblPrecio.setStyle("-fx-font-weight: bold;");
        lblStock.setStyle("-fx-font-weight: bold;");
        lblPesooTamano.setStyle("-fx-font-weight: bold;");
        lblCantidad.setStyle("-fx-font-weight: bold;");
        lblTotal.setStyle("-fx-font-weight: bold;");
        lblFiltroE.setStyle("-fx-font-weight: bold;");




        hbTamPes.setSpacing(10);


        tabla.setOnMouseClicked(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                lbldetProd.setText(seleccionado.getNombre());
                lbldetPre.setText(String.valueOf(seleccionado.getPrecio()));
                lbldetSto.setText(String.valueOf(seleccionado.getStock()));

                if (seleccionado instanceof Alimento) {
                    Alimento alimento = (Alimento) seleccionado;
                    lblPesooTamano.setText("Peso: ");
                    lbldetPesoTam.setText(alimento.getPesoKg() + " kg");
                } else if (seleccionado instanceof Accesorio) {
                    Accesorio accesorio = (Accesorio) seleccionado;
                    lblPesooTamano.setText("Tamaño: ");
                    lbldetPesoTam.setText(accesorio.getTamano());
                }
            }
        });

        txtCantiad.setOnKeyReleased(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado != null && !txtCantiad.getText().trim().isEmpty()) {
                try {

                    int cantidad = Integer.parseInt(txtCantiad.getText().trim());
                    if(cantidad>0){
                        lbldetTotal.setText(String.valueOf(seleccionado.calcularTotal(cantidad)));
                    }else{
                        JOptionPane.showMessageDialog(null, "Advertencia: Caracteres incorrectos","Caracter invalido",1);

                        lbldetTotal.setText("0");
                    }

                } catch (NumberFormatException e) {
                    lbldetTotal.setText("0");
                }
            } else {
                lbldetTotal.setText("0");
            }
        });
        btnVender.setOnAction(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(null, "Selecciona un producto de la tabla.");
                return;
            }

            try {
                int cantidad = Integer.parseInt(txtCantiad.getText().trim());
                int total = seleccionado.calcularTotal(cantidad);
                lbldetTotal.setText(String.valueOf(total));



                if (controler.venderProducto(seleccionado, cantidad)) {
                    JOptionPane.showMessageDialog(null, "Venta exitosa. Total: $" + total);

                    // Actualizar tabla y limpiar los labels
                    tabla.setItems(controler.filtrarPorEspecie(cbFiltro.getValue()));
                    lbldetProd.setText("");
                    lbldetPre.setText("");
                    lbldetSto.setText("");
                    lblPesooTamano.setText("");
                    lbldetPesoTam.setText("");
                    txtCantiad.clear();
                    lbldetTotal.setText("0");


                } else if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a 0.","CANTIDAD INVALIDA",1);
                    lbldetTotal.setText("0");
                    txtCantiad.clear();
                } else {
                    JOptionPane.showMessageDialog(null, "Stock insuficiente.","ERROR STOCK",0);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingresa un número válido en cantidad.","ERROR",0);
            }
        });




        VBox vbDetalle = new VBox(hbProdu,hbPreci,hbStock,hbCant,hbTotal,hbTamPes,btnVender,btnVolver);
        vbDetalle.setPadding(new Insets(40,20,20,20));
        vbDetalle.setSpacing(5);
        VBox vbVentas = new VBox(hbFiltro,tabla);
        vbVentas.setPadding(new Insets(10));
        vbVentas.setSpacing(5);

        HBox hbInterfazVenta = new HBox(vbVentas,vbDetalle);
        hbInterfazVenta.setPadding(new Insets(20));
        hbInterfazVenta.setSpacing(10);
        Scene scene = new Scene(hbInterfazVenta,820,500);
        stage.setTitle("Tienda de mascotas - Ventas");
        stage.setScene(scene);
        stage.show();





    }


}
