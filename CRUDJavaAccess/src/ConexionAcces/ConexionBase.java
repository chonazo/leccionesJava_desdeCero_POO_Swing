package ConexionAcces;

import java.sql.*;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ConexionBase {

    Connection conectar = null;
    Statement sentencia = null;
    ResultSet resultado = null;

    public ConexionBase() {
        try {
            String rutaDB = "C:\\Curso\\JavaAcces.accdb";
            String Url = "jdbc:ucanaccess://" + rutaDB;
            conectar = DriverManager.getConnection(Url);
            sentencia = conectar.createStatement();
            //JOptionPane.showMessageDialog(null, "CONEXION EXITOSA");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "CONEXION ERRONEA " + e);
            System.exit(0);
        }
    }

    public Connection getConnection() {
        return conectar;
    }

    public void Desconexion() {
        try {
            conectar.close();
            System.exit(0);
        } catch (SQLException ex) {
            Logger.getLogger(ConexionBase.class.getName()).log(Level.SEVERE,null,ex);
        }
    }

}
