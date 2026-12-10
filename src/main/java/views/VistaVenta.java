package views;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VistaVenta {

    public void gestionarVenta (Stage stage){
        Label lblPlaceholder = new Label("En construccion");

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event->{
            TiendaPrincipal volElecc = new TiendaPrincipal();
            volElecc.pantallaPrincipal(stage);



        });

        VBox vbVentas = new VBox(lblPlaceholder,btnVolver);
        vbVentas.setAlignment(Pos.CENTER);
        HBox hbInterfazVenta = new HBox(vbVentas);
        Scene scene = new Scene(hbInterfazVenta,700,500);
        stage.setTitle("Tienda de mascotas - Inventario");
        stage.setScene(scene);
        stage.show();





    }


}
