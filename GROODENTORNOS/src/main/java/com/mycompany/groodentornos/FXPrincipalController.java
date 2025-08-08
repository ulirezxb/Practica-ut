/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.groodentornos;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
// Import the Conexion class if it exists in the Clases package
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Alert;

/**
 * FXML Controller class
 *
 * @author DELL
 */
public class FXPrincipalController implements Initializable {

    @FXML
    private ComboBox<String> cbSexo = new ComboBox<>();

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellidos;

    @FXML
    private TextField txtIDUsuario;

    @FXML
    private TableView<Object[]> BDtableview;

    /**
     * Initializes the controller class.
     * 
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        /*
         * Clases.Conexion objetoConexion = new Clases.Conexion();
         * objetoConexion.establecerConexion();
         */

        Clases.Usuarios objetoUsuarios = new Clases.Usuarios();
        objetoUsuarios.mostrarSexoCombo(cbSexo);
        objetoUsuarios.mostrarUsuarios(BDtableview);

    }

    @FXML
    private void agregarUsuario(ActionEvent event) {
        Clases.Usuarios objetoUsuarios = new Clases.Usuarios();

        // Validar que los campos no estén vacíos
        if (txtNombre.getText().isEmpty() || txtApellidos.getText().isEmpty() || cbSexo.getValue() == null) {
            showAlert("Error", "Por favor, complete todos los campos.");
            return;
        }

        // Agregar el usuario
        objetoUsuarios.agregarUsuario(txtNombre, txtApellidos, cbSexo);
        objetoUsuarios.mostrarUsuarios(BDtableview);

        // Limpiar los campos después de agregar el usuario
        txtNombre.clear();
        txtApellidos.clear();
        cbSexo.setValue(null);
    }

    @FXML
    private void seleccionarUsuario(MouseEvent event) {
        Clases.Usuarios objetoUsuarios = new Clases.Usuarios();
        objetoUsuarios.SeleccionarUsuario(BDtableview, txtIDUsuario, txtNombre, txtApellidos, cbSexo);;
    }

    @FXML
    private void modificarUsuario(ActionEvent event) {
        Clases.Usuarios objetoUsuarios = new Clases.Usuarios();

        // Validar que los campos no estén vacíos
        if (txtNombre.getText().isEmpty() || txtApellidos.getText().isEmpty() || cbSexo.getValue() == null
                || txtIDUsuario.getText().isEmpty()) {
            showAlert("Error", "Por favor, complete todos los campos.");
            return;
        }

        // Modificar el usuario
        objetoUsuarios.modificarUsuario(txtNombre, txtApellidos, cbSexo, txtIDUsuario);
        objetoUsuarios.mostrarUsuarios(BDtableview);

        // Limpiar los campos después de modificar el usuario
        txtNombre.clear();
        txtApellidos.clear();
        cbSexo.setValue(null);
        txtIDUsuario.clear();
    }

    @FXML
    private void eliminarUsuario(ActionEvent event) {
        Clases.Usuarios objetoUsuarios = new Clases.Usuarios();

        // Validar que el campo de ID no esté vacío
        if (txtIDUsuario.getText().isEmpty()) {
            showAlert("Error", "Por favor, ingrese el ID del usuario a eliminar.");
            return;
        }

        // Eliminar el usuario
        objetoUsuarios.eliminarUsuario(txtIDUsuario);
        objetoUsuarios.mostrarUsuarios(BDtableview);

        // Limpiar el campo de ID después de eliminar el usuario
        txtIDUsuario.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();

    }
}
