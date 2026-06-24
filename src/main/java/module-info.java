module com.example.sistemanatacion {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    //linea importante
    opens com.example.sistemanatacion.modelo to javafx.base;

    opens com.example.sistemanatacion to javafx.fxml;
    exports com.example.sistemanatacion;
}