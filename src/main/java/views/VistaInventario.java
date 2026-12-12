package views;



import controller.ProductoController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;


public class VistaInventario {
    // Metodo que limpia los campos del formulario y la selección de la tabla
    // después de realizar una operación exitosa.
    public void limpiarFormulario(TextField txtNombre,
                                  ComboBox<String> cbEspecie,
                                  ComboBox<String> cbCategoria,
                                  TextField txtPrecio,
                                  TextField txtStock,
                                  TextField txtPeso,
                                  ComboBox<String> cbTamano,
                                  TableView<Producto> tabla) {

        txtNombre.clear();
        cbEspecie.setValue(null);
        cbCategoria.setValue(null);
        txtPrecio.clear();
        txtStock.clear();
        txtPeso.clear();
        cbTamano.setValue(null);

        txtPeso.setDisable(true);
        cbTamano.setDisable(true);

        tabla.getSelectionModel().clearSelection();
    }

    public void gestionarInv (Stage stage){

        ProductoController controlador = new ProductoController();

        TableView<Producto> tabla = new TableView<>();
        tabla.setItems(controlador.listarProductos());


        Label lblNombre = new Label("Nombre: ");
        TextField txtNombre = new TextField();
        HBox hbNombres = new HBox(lblNombre,txtNombre);
        hbNombres.setSpacing(7);

        Label lblEspecie = new Label("Especie:");
        ComboBox<String> cbEspecie = new ComboBox<>();
        cbEspecie.getItems().addAll("Felino","Canino", "Ambos");
        HBox hbEspecie = new HBox(lblEspecie,cbEspecie);
        hbEspecie.setSpacing(15);

        Label lblCategoria = new Label("Categoria:");
        ComboBox<String> cbCategoria = new ComboBox<>();
        cbCategoria.getItems().addAll("Alimento","Accesorio");
        HBox hbCategoria = new HBox(lblCategoria,cbCategoria);
        hbCategoria.setSpacing(3);

        Label lblPrecio = new Label("Precio:");
        TextField txtPrecio = new TextField();
        HBox hbPrecio = new HBox(lblPrecio,txtPrecio);
        hbPrecio.setSpacing(20);

        Label lblStock = new Label("Stock:");
        TextField txtStock = new TextField();
        HBox hbStock = new HBox(lblStock,txtStock);
        hbStock.setSpacing(24);

        Label lblPeso = new Label("Peso (kg):");
        TextField txtPeso = new TextField();
        HBox hbPeso = new HBox(lblPeso,txtPeso);
        hbPeso.setSpacing(4);

        Label lblTamano = new Label("Tamaño: ");
        ComboBox<String> cbTamano = new ComboBox<>();
        cbTamano.getItems().addAll("Pequeño","Mediano","Grande", "Unico");
        HBox hbTamano = new HBox(lblTamano,cbTamano);
        hbTamano.setSpacing(7);

        Label lblMensaje = new Label();

        cbCategoria.setOnAction(event -> { ///Se habilitan los compos especificos de la categoria para evitar inghresar datos q no son
            if ("Alimento".equals(cbCategoria.getValue())){
                txtPeso.setDisable(false);
                cbTamano.setDisable(true);
                cbTamano.setValue(null);
            } else if ("Accesorio".equals(cbCategoria.getValue())) {
                txtPeso.setDisable(true);
                cbTamano.setDisable(false);
                txtPeso.clear();
            }
        });


        /// formulario izuquierda ///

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

        ///no se agregan col de peso y tamaño pq son atributos de la clase hija.
        ///La tabla es de tipo producto y muestra los atibutos propios
        ///El peso y tamaño lo mostramos en el formulario al seleccionar un producto


        tabla.getColumns().addAll(colId,colNombre,colEspecie,colCategoria,colPrecio,colStock); /// da problemas investigare que hacer aqui
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Obtiene el producto seleccionado de la tabla y carga sus datos
        // en el formulario, identificando la clase hija correspondiente
        // para mostrar su peso o tamaño

        tabla.setOnMouseClicked(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();

            if (seleccionado != null){
                txtNombre.setText(seleccionado.getNombre());
                cbEspecie.setValue(seleccionado.getEspecie());
                cbCategoria.setValue(seleccionado.getCategoria());
                txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
                txtStock.setText(String.valueOf(seleccionado.getStock()));

                if (seleccionado instanceof Alimento){
                    Alimento alimento = (Alimento) seleccionado;
                    txtPeso.setText(String.valueOf(alimento.getPesoKg()));
                }else if (seleccionado instanceof Accesorio){
                    Accesorio accesorio = (Accesorio) seleccionado;
                    cbTamano.setValue(accesorio.getTamano());
                }

            }
        });

        ///Obtiene los datos y crea objeto respectivo. usa controlador ára registrar el producto
        /// en la bdd y actualiza la tabla si es exitoso

        Button btnGuardar = new Button("Guardar");
        btnGuardar.setOnAction(event -> {
            if (txtNombre.getText().isEmpty() || ///Controla los campos vacios
                    cbEspecie.getValue() == null ||
                    txtPrecio.getText().isEmpty() ||
                    txtStock.getText().isEmpty()){
                lblMensaje.setText("Debe completar todos los campos");
                return;
            }

            try{
                String nombre = txtNombre.getText();
                String especie = cbEspecie.getValue();
                String categoria = cbCategoria.getValue();

                int precio = Integer.parseInt(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                if(precio <= 0 || stock < 0){ ///Valida precio y stock
                    lblMensaje.setText("Precio o strock invalido");
                }

                Producto producto;

                if ("Alimento".equals(categoria)){
                    double peso = Double.parseDouble(txtPeso.getText());
                    if(peso <= 0){ //valida peso de categoria alimento
                        lblMensaje.setText("El peso debe ser mayor a cero");
                        return;
                    }
                    producto = new Alimento (0, nombre, especie, precio, stock, peso);
                }else {
                    String tamano = cbTamano.getValue();
                    if(tamano == null){ //Valida tamaño de accesrio
                        lblMensaje.setText("Debe selecciona run tamaño");
                        return;
                    }
                    producto = new Accesorio(0, nombre, especie, precio, stock, tamano);
                }

                if (controlador.registrarProducto(producto)){
                    lblMensaje.setText("Producto registrado con exito");
                    tabla.setItems(controlador.listarProductos());
                    limpiarFormulario(txtNombre, cbEspecie, cbCategoria,
                            txtPrecio, txtStock, txtPeso, cbTamano, tabla);
                }else{
                    lblMensaje.setText("Error al ingresar producto");
                }

            } catch (NumberFormatException e) {
                lblMensaje.setText("Debe ingredar valores numericos validos");
            }
        });


        // Obtiene el producto seleccionado y valida los nuevos datos.
        // Conserva el ID original para modificar el registro existente
        // en la base de datos mediante el controlador y actualiza la tabla.
        Button btnModificar = new Button("Modificar");
        btnModificar.setOnAction(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                lblMensaje.setText("Debe seleccionar un producto");
                return;
            }

            if (txtNombre.getText().isEmpty() ||
                    cbEspecie.getValue() == null ||
                    cbCategoria.getValue() == null ||
                    txtPrecio.getText().isEmpty() ||
                    txtStock.getText().isEmpty()) {

                lblMensaje.setText("Debe completar todos los campos");
                return;
            }

            try {

                int id = seleccionado.getId();
                String nombre = txtNombre.getText();
                String especie = cbEspecie.getValue();
                String categoria = cbCategoria.getValue();

                int precio = Integer.parseInt(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                if (precio <= 0 || stock < 0) {
                    lblMensaje.setText("Precio o stock inválido");
                    return;
                }

                Producto producto;

                if ("Alimento".equals(categoria)) {

                    double peso = Double.parseDouble(txtPeso.getText());

                    if (peso <= 0) {
                        lblMensaje.setText("El peso debe ser mayor a cero");
                        return;
                    }

                    producto = new Alimento(id, nombre, especie, precio, stock, peso);

                } else {

                    String tamano = cbTamano.getValue();

                    if (tamano == null) {
                        lblMensaje.setText("Debe seleccionar un tamaño");
                        return;
                    }

                    producto = new Accesorio(id, nombre, especie, precio, stock, tamano);
                }

                if (controlador.modificarProducto(producto)) {
                    lblMensaje.setText("Producto modificado correctamente");
                    tabla.setItems(controlador.listarProductos());
                    limpiarFormulario(txtNombre, cbEspecie, cbCategoria,
                            txtPrecio, txtStock, txtPeso, cbTamano, tabla);
                } else {
                    lblMensaje.setText("Error al modificar producto");
                }

            } catch (NumberFormatException e) {
                lblMensaje.setText("Debe ingresar valores numéricos válidos");
            }
        });


        // Verifica que exista un producto seleccionado y utiliza
        // su id para eliminarlo de la base de datos mediante
        // el controlador dsp actualiza la tabla
        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(event -> {
            Producto seleccionado = tabla.getSelectionModel().getSelectedItem();

            if (seleccionado == null){
                lblMensaje.setText("Debe seleccionar un producto");
                return;
            }

            if(controlador.eliminarProducto(seleccionado.getId())){
                lblMensaje.setText("Producto eliminado correctamente");
                tabla.setItems(controlador.listarProductos());
                limpiarFormulario(txtNombre, cbEspecie, cbCategoria,
                        txtPrecio, txtStock, txtPeso, cbTamano, tabla);
            }else{
                lblMensaje.setText("Error al eliminar producto");
            }
        });



        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event->{
            TiendaPrincipal volElecc = new TiendaPrincipal();
            volElecc.pantallaPrincipal(stage);
        });

        HBox hbBotones = new HBox(btnGuardar, btnModificar, btnEliminar);
        HBox hbBotones2 = new HBox(btnVolver);

        hbBotones.setPadding(new Insets(5));
        hbBotones.setSpacing(5);
        hbBotones2.setPadding(new Insets(5));





        VBox vbForm = new VBox(hbNombres,
                hbEspecie,
                hbCategoria,
                hbPrecio,hbStock,
                hbPeso,
                hbTamano,
                hbBotones,
                hbBotones2,
                lblMensaje);
        vbForm.setPadding(new Insets(5));
        vbForm.setSpacing(5);
        HBox hbInterfazProd = new HBox(vbForm, tabla);
        hbInterfazProd.setSpacing(5);

        Scene scene = new Scene(hbInterfazProd,800,500);
        stage.setTitle("Tienda de mascotas - Inventario");
        stage.setScene(scene);
        stage.show();




    }


}
