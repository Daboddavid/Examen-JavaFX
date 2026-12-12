package views;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TiendaPrincipal {
    public void pantallaPrincipal(Stage stage) {
        Label lblTitulo = new Label("TIENDA DE MASCOTAS");
        lblTitulo.setFont(new Font("Arial",24));

        Label lblSubtitulo = new Label("Alimentos y accesorios para perros y gatos");
        lblSubtitulo.setTextFill(Color.GRAY);

        Button btnGestion = new Button("Gestionar productos");
        btnGestion.setOnAction(event->{
            VistaInventario cambioGestion = new VistaInventario();
            cambioGestion.gestionarInv(stage);

        });






        Button btnRealizarVenta = new Button("Realizar venta");
        btnRealizarVenta.setOnAction(evemt->{
            VistaVenta cambioVenta = new VistaVenta();
            cambioVenta.gestionarVenta(stage);



        });




        VBox vbSeleccionPrin = new VBox(lblTitulo,lblSubtitulo,btnGestion,btnRealizarVenta);
        vbSeleccionPrin.setPadding(new Insets(40,40,20,40));
        vbSeleccionPrin.setAlignment(Pos.CENTER);

        vbSeleccionPrin.setSpacing(15);
        Scene scenep = new Scene( vbSeleccionPrin,400,300);
        stage.setTitle("Tienda de mascotas");
        stage.setScene(scenep);
        stage.show();
        
        



    }
}
