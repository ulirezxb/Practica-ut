package Clases;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.concurrent.Callable;

import com.mycompany.groodentornos.FXPrincipalController;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Alert;
import javafx.scene.control.Cell;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import Clases.Conexion;

/**
 *
 * @author Paola Garcia
 */
public class Usuarios {
    
    public void mostrarSexoCombo(ComboBox<String> comboSexo){
        Conexion objetoConexion = new Conexion();

        comboSexo.getItems().clear();
        
        comboSexo.setValue("Seleccione sexo");
        
        String sql ="select * from sexo;";
        
        try {
            Statement st = objetoConexion.establecerConexion().createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {    
                int idSexo = rs.getInt("id");
                
                String nombreSexo = rs.getString("sexo");
                
                comboSexo.getItems().add(nombreSexo);
                comboSexo.getProperties().put(nombreSexo, idSexo);
                
            }
        } catch (Exception e) {
            
            showAlert("ERROR", "Error al mostrar sexos: " + e.toString());
        }
             
        finally{
            objetoConexion.cerrarConexion();
        }
    }


    public void agregarUsuario(TextField nombre, TextField apellidos, ComboBox<String> comboSexo){

        Conexion objetoConexion = new Conexion();

        String consulta = "insert into usuarios (nombre, apellidos, fksexo) values (?, ?, ?)";
        
        try {
            
            CallableStatement cs = objetoConexion.establecerConexion().prepareCall(consulta);

            cs.setString(1, nombre.getText());
            cs.setString(2, apellidos.getText());
            
            String  sexoSeleccionado = comboSexo.getSelectionModel().getSelectedItem();

            int idSexo = (int) comboSexo.getProperties().get(sexoSeleccionado);

            cs.setInt(3, idSexo);

            cs.execute();
            //showAlert("Éxito", "Usuario agregado correctamente.");
        } catch (Exception e) {
            showAlert("ERROR", "Error al agregar usuario: " + e.toString());
        }
        finally {
            objetoConexion.cerrarConexion();
        }

    }

    public void SeleccionarUsuario(TableView<Object[]> tablaUsuarios, TextField IDUsuario, TextField Nombre, TextField Apellidos, ComboBox<String> cbSexo) {
        tablaUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                Object[] fila = newSelection;
                IDUsuario.setText(fila[0].toString());
                Nombre.setText(fila[1].toString());
                Apellidos.setText(fila[2].toString());
                cbSexo.setValue(fila[3].toString());
            }else{
                showAlert("ERROR", "No se ha seleccionado ningún usuario.");
            }
        });
    }
    
    public void mostrarUsuarios(TableView<Object[]> tablaUsuarios){

        Conexion objetoConexion = new Conexion();

        String consulta = "select usuarios.id,usuarios.nombre,usuarios.apellidos,sexo.sexo from usuarios inner join sexo on usuarios.fksexo = sexo.id;";
        TableColumn<Object[], String> columnaID = new TableColumn<>("ID");
        TableColumn<Object[], String> columnaNombre = new TableColumn<>("Nombre");
        TableColumn<Object[], String> columnaApellidos = new TableColumn<>("Apellidos");
        TableColumn<Object[], String> columnaSexo = new TableColumn<>("Sexo ");

        columnaID.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[0].toString()));
        columnaNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[1].toString()));
        columnaApellidos.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[2].toString()));
        columnaSexo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue()[3].toString()));

        tablaUsuarios.getItems().clear();
        tablaUsuarios.getColumns().clear();

        tablaUsuarios.getColumns().addAll(columnaID, columnaNombre, columnaApellidos, columnaSexo);
        


        try {
            Statement st = objetoConexion.establecerConexion().createStatement();
            ResultSet rs = st.executeQuery(consulta);

            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("apellidos");
                fila[3] = rs.getString("sexo");

                tablaUsuarios.getItems().add(fila);
                
            }
          
        }catch (Exception e) {
            showAlert("ERROR", "Error al mostrar usuarios: " + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }

    }

    public void modificarUsuario(TextField Nombre, TextField Apellidos, ComboBox<String> cbSexo, TextField IDUsuario){
        String consulta = "update usuarios set nombre = '" + Nombre.getText() + "', apellidos = '" + Apellidos.getText() + "', fksexo = " + cbSexo.getProperties().get(cbSexo.getValue()) + " where id= " + IDUsuario.getText() + ";";

        Conexion objetoConexion = new Conexion();
        try {
            Statement st = objetoConexion.establecerConexion().createStatement();
            st.executeUpdate(consulta);
           // showAlert("Éxito", "Usuario modificado correctamente.");
        } catch (Exception e) {
            showAlert("ERROR", "Error al modificar usuario: " + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }

    }
    
    public void eliminarUsuario(TextField txtIDUsuario){

        String consulta = "Delete from usuarios where id = " + txtIDUsuario.getText() + ";";

        Conexion objetoConexion = new Conexion();
        try {
            Statement st = objetoConexion.establecerConexion().createStatement();
            st.executeUpdate(consulta);
           // showAlert("Éxito", "Usuario eliminado correctamente.");
        } catch (Exception e) {
            showAlert("ERROR", "Error al eliminar usuario: " + e.toString());
        } finally {
            objetoConexion.cerrarConexion();
        }

    }


        private void showAlert(String title, String content){
        Alert alert = new Alert (Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    
}
    
}