/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import javafx.scene.control.Alert;
/**
 *
 * @author DELL
 */
public class Conexion {
    
    Connection conectar = null;
    String usuario = "root";
    String contrasenia = "20061101";
    String bd = "bdusuarios";
    String ip = "127.0.0.1";
    String puerto = "3306";
    
    String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd;
    
    public Connection establecerConexion(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conectar = DriverManager.getConnection(cadena, usuario, contrasenia);
           // showAlert("Mensaje","Se conectó a la base de datos");
            
        } catch (Exception e) {
            showAlert("Mensaje", "No se conecto a la base de datos. \nerror" + e.toString());
        }
        
        return conectar;
    }
        private void showAlert(String title,String content){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        
        }  
        
        public void cerrarConexion(){
        
            try {
                if (conectar != null && !conectar.isClosed()) {
                    conectar.close();
                    // showAlert("Mensaje","Conexion cerrada");
                }
            } catch (Exception e) {
                showAlert("Mensaje","Error al cerrar la conexion" + e.toString());
            }
        
        }
}
