
package MostarTabla;

import java.sql.*;
import javax.swing.JOptionPane;
public class Conexion {
    //variable para guardar el estado de la conexion a nuestra BD
    private static Connection conexion;
    //creamos una variable para crear una sola instancia
    private static Conexion instancia;
    //variable para los datos de la BD
    private static final String URL ="jdbc:mysql://localhost/bd_productos?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "1234";

    private Conexion() {
    }
      
    
   public Connection conectar(){
       try {
           //cargamos el driver
           Class.forName("com.mysql.cj.jdbc.Driver");
           //nos conectamos a la base de datos
           conexion = DriverManager.getConnection(URL, USERNAME, PASSWORD);
           //JOptionPane.showMessageDialog(null,"CONEXION EXISTOSA");
            return conexion;
       } catch (ClassNotFoundException | SQLException e) {
           //JOptionPane.showMessageDialog(null, "ERROR NO SE PUEDO REALIZAR LA CONEXION"+e.getMessage());
           System.out.println(e);
           return conexion;
       }
   }
   
   public void cerrarConexion() throws SQLException{
       try {
           conexion.close();
           //JOptionPane.showMessageDialog(null, "SE DESCONECTO DE LA BASE DE DATOS ");
       } catch (SQLException e) {
           //JOptionPane.showMessageDialog(null, "ERROR : "+e.getMessage());
           System.out.println(e);
           conexion.close();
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
