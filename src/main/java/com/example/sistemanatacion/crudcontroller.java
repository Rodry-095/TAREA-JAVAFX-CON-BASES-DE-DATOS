package com.example.sistemanatacion;

import com.example.sistemanatacion.dao.ParticipanteDAO;
import com.example.sistemanatacion.modelo.Participante;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;

public class crudcontroller {

    @FXML private TextField txtcedula, txtnombre, txtapellido, txtedad, txtcorreo;
    @FXML private ComboBox<String> cbestadocivil, cbcategoria;
    @FXML private TextArea txtobservaciones;
    @FXML private ToggleGroup jornadagroup;
    @FXML private TableView<Participante> tableview;

    @FXML private TableColumn<Participante, Integer> colid, coledad;
    @FXML private TableColumn<Participante, String> colcedula, colnombre, colapellido, colcorreo, colestadocivil, coljornada, colcategoria;

    private final ParticipanteDAO dao = new ParticipanteDAO();

    @FXML
    public void initialize() {
        cbestadocivil.getItems().addAll("Soltero/a", "Casado/a", "Divorciado/a", "Viudo/a");
        cbcategoria.getItems().addAll("Infantil", "Juvenil", "Adulto", "Senior");

        // Asignación de fábricas
        colid.setCellValueFactory(new PropertyValueFactory<>("id"));
        colcedula.setCellValueFactory(new PropertyValueFactory<>("cedula"));
        colnombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colapellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        coledad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colcorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        colestadocivil.setCellValueFactory(new PropertyValueFactory<>("estadoCivil"));
        coljornada.setCellValueFactory(new PropertyValueFactory<>("jornada"));
        colcategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        cargarTabla();

        tableview.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) llenarCampos(newSel);
        });
    }

    private void cargarTabla() {
        // Obtenemos la lista y la ponemos en el TableView
        tableview.setItems(FXCollections.observableArrayList(dao.listar()));
    }

    private void llenarCampos(Participante p) {
        txtcedula.setText(p.getCedula());
        txtnombre.setText(p.getNombre());
        txtapellido.setText(p.getApellido());
        txtedad.setText(String.valueOf(p.getEdad()));
        txtcorreo.setText(p.getCorreo());
        cbestadocivil.setValue(p.getEstadoCivil());
        cbcategoria.setValue(p.getCategoria());
        txtobservaciones.setText(p.getObservaciones());

        for (Toggle t : jornadagroup.getToggles()) {
            if (t instanceof RadioButton && ((RadioButton) t).getText().equals(p.getJornada())) {
                jornadagroup.selectToggle(t);
            }
        }
    }

    @FXML protected void onguardarclick(ActionEvent event) {
        try {
            RadioButton rb = (RadioButton) jornadagroup.getSelectedToggle();
            Participante p = new Participante(0, txtcedula.getText(), txtnombre.getText(), txtapellido.getText(),
                    Integer.parseInt(txtedad.getText()), txtcorreo.getText(), cbestadocivil.getValue(),
                    rb.getText(), cbcategoria.getValue(), txtobservaciones.getText());
            dao.insertar(p);
            cargarTabla(); // Refresca inmediatamente
            onlimpiarclick(null);
            mostrarAlerta("Éxito", "Registrado correctamente.");
        } catch (Exception e) {
            e.printStackTrace(); // Útil para ver qué falla
            mostrarAlerta("Error", "Verifica los datos ingresados.");
        }
    }

    @FXML protected void onactualizarclick(ActionEvent event) {
        Participante p = tableview.getSelectionModel().getSelectedItem();
        if (p == null) return;
        try {
            RadioButton rb = (RadioButton) jornadagroup.getSelectedToggle();
            p.setCedula(txtcedula.getText());
            p.setNombre(txtnombre.getText());
            p.setApellido(txtapellido.getText());
            p.setEdad(Integer.parseInt(txtedad.getText()));
            p.setCorreo(txtcorreo.getText());
            p.setEstadoCivil(cbestadocivil.getValue());
            p.setJornada(rb.getText());
            p.setCategoria(cbcategoria.getValue());
            p.setObservaciones(txtobservaciones.getText());
            dao.actualizar(p);
            cargarTabla();
            mostrarAlerta("Éxito", "Actualizado correctamente.");
        } catch (Exception e) { mostrarAlerta("Error", "Error al actualizar."); }
    }

    @FXML protected void oneliminarclick(ActionEvent event) {
        Participante p = tableview.getSelectionModel().getSelectedItem();
        if (p == null) return;
        dao.eliminar(p.getId());
        cargarTabla();
        onlimpiarclick(null);
    }

    @FXML protected void onlimpiarclick(ActionEvent event) {
        txtcedula.clear(); txtnombre.clear(); txtapellido.clear(); txtedad.clear();
        txtcorreo.clear(); txtobservaciones.clear();
        cbestadocivil.setValue(null); cbcategoria.setValue(null);
        jornadagroup.selectToggle(null);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}