package views;



import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;


public class VistaInventario {
    public void gestionarInv (Stage stage){
        ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
        ObservableList<Alimento> listaAlimento = FXCollections.observableArrayList();
        ObservableList<Accesorio> listaAccesorio = FXCollections.observableArrayList();
        listaProductos.addAll(listaAlimento);
        listaProductos.addAll(listaAccesorio);

        TableView<Producto> tabla = new TableView<>();
        ///// para la tabla ///




        Label lblNombre = new Label("Nombre: ");
        TextField txtNombre = new TextField();
        HBox hbNombres = new HBox(lblNombre,txtNombre);
        Label lblEspecie = new Label("Especie:");
        ComboBox<String> cbEspecie = new ComboBox<>();
        cbEspecie.getItems().addAll("Felino","Canino");
        HBox hbEspecie = new HBox(lblEspecie,cbEspecie);
        Label lblCategoria = new Label("Categoria:");
        ComboBox<String> cbCategoria = new ComboBox<>();
        cbCategoria.getItems().addAll("Alimento","Accesorio");
        HBox hbCategoria = new HBox(lblCategoria,cbCategoria);
        Label lblPrecio = new Label("Precio:");
        TextField txtPrecio = new TextField();
        HBox hbPrecio = new HBox(lblPrecio,txtPrecio);
        Label lblStock = new Label("Stock:");
        TextField txtStock = new TextField();
        HBox hbStock = new HBox(lblStock,txtStock);
        Label lblPeso = new Label("Peso (kg):");
        TextField txtPeso = new TextField();
        HBox hbPeso = new HBox(lblPeso,txtPeso);
        Label lblTamano = new Label("Tamaño: ");
        ComboBox<String> cbTamano = new ComboBox<>();
        cbTamano.getItems().addAll("Pequeño","Mediano","Grande");
        HBox hbTamano = new HBox(lblTamano,cbTamano);

        /// formulario izuquierda ///

        TableColumn<Producto,Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Producto, String>colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        TableColumn<Producto, String>colEspecie = new TableColumn<>("Especie");
        colEspecie.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEspecie()));
        TableColumn<Producto, String>colCategoria = new TableColumn<>("Categoria");
        colCategoria.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria()));
        TableColumn<Producto, Integer> colPrecio = new TableColumn<>("Precio ($)");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecio()));
        TableColumn<Producto,Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getStock()));

        /// problemas por la clase hija ///

        TableColumn<Alimento,Double> colPeso = new TableColumn<>("Peso (Kg)");
        colPeso.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPesoKg()));



        TableColumn<Accesorio, String> colTamano = new TableColumn<>("Tamaño");
        colTamano.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTamano()));



        tabla.getColumns().addAll(colId,colNombre,colEspecie,colCategoria,colPrecio,colStock); /// da problemas investigare que hacer aqui
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event->{
            TiendaPrincipal volElecc = new TiendaPrincipal();
            volElecc.pantallaPrincipal(stage);



        });

        HBox hbBotones = new HBox(btnVolver);






        VBox vbForm = new VBox(hbNombres,hbEspecie,hbCategoria,hbPrecio,hbStock,hbPeso,hbTamano,hbBotones);
        HBox hbInterfazProd = new HBox(vbForm);
        Scene scene = new Scene(hbInterfazProd,700,500);
        stage.setTitle("Tienda de mascotas - Inventario");
        stage.setScene(scene);
        stage.show();




    }


}
