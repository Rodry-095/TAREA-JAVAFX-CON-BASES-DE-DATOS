package com.example.sistemanatacion;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class logincontroller {

    @FXML private TextField txtusuario;
    @FXML private PasswordField txtcontrasenia;
    @FXML private Button btningresar;
    @FXML private Button btnsalir;

    @FXML
    protected void oningresarclick() {
        String usuario = txtusuario.getText();
        String password = txtcontrasenia.getText();

        //logica de usuario y contraseña
        if (usuario.equals("admin") && password.equals("123")) {
            try {
                //usamos la ruta absoluta desde la raíz de los recursos para asegurar que encuentre el archivo
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/sistemanatacion/crud-view.fxml"));

                Stage stage = new Stage();
                stage.setTitle("Sistema de Natación - CRUD");
                stage.setScene(new Scene(fxmlLoader.load()));
                stage.show();

                //cerramos la ventana del login de forma segura
                Stage loginStage = (Stage) btningresar.getScene().getWindow();
                loginStage.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Usuario o contraseña incorrectos.");
            alert.showAndWait();
        }
    }

    @FXML
    protected void onsalirclick() {
        Stage stage = (Stage) btnsalir.getScene().getWindow();
        stage.close();
    }
}