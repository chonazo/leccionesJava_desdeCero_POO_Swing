
package com.mycompany.bd_productos;
import java.awt.HeadlessException;
import java.sql.*;
import javax.swing.JOptionPane;
public class Conexion {
    //variable para guardar el tipo de conxion a nuestra bd 
    private static Connection conexion;
   //variable para crear una sola instancia 
    private static Conexion instancia;
    
    //creamos variables para conectarnos a nuestra bd
    private static final String URL = "jdbc:mysql://localhost/bd_registros";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1234";
    
    //Creamos el metodo para conectar a la bd
    public Connection conectar(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
           // JOptionPane.showMessageDialog(null, "Conexion exitosa");
            
            return conexion;
        } catch (ClassNotFoundException | SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "No se pudo realizar la conexion"+e);
        }
        
        return conexion;
    }
    
     //Metodo para cerrar conexion
    public void cerrarConexion() throws SQLException{
        try {
            conexion.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error"+e);
        }finally{
            conexion.close();
        }
    }
    
    //Patron singleton
    public static Conexion getInstance(){
        if(instancia == null){
            instancia = new Conexion();
        }
        return instancia;
    }
    
    public static void main(String[] args) {
        Conexion conexion = new Conexion();
        conexion.conectar();
    }
        
}
