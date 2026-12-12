module com.example.tiendaproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires mysql.connector.j;
    requires java.desktop;

    opens com.example.tiendaproject to javafx.fxml;
    exports com.example.tiendaproject;

    opens model to javafx.base;
}