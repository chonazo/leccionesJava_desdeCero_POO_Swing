package datos;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;
import javax.swing.JOptionPane;
import org.apache.commons.dbcp2.*;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost/control_clientes";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";
    private static Conexion instancia;

    public Conexion() {
    }

    public DataSource obtenerFuenteDeDatos() {

        BasicDataSource datos = new BasicDataSource();
        datos.setUrl(URL);
        datos.setUsername(USER);
        datos.setPassword(PASSWORD);
       // datos.setInitialSize(50);//Para estableser numero de conexiones a la BD
        return datos;
    }

    public Connection conectar() throws SQLException {

        return obtenerFuenteDeDatos().getConnection();
    }

    public void desconectar(Connection conexion) {
        try {
            conexion.close();
        } catch (SQLException error) {
            System.out.println(error);
        }
    }

    public void cerrarResultSet(ResultSet resultado) {
        try {
            resultado.close();
        } catch (SQLException error) {
            System.out.println(error);
        }
    }

    public void cerrarStatement(PreparedStatement statement) {
        try {
            statement.close();
        } catch (SQLException error) {
            System.out.println(error);
        }
    }

    public static Conexion getInstance() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public static void main(String[] args) {
        try {
            Conexion conexion = new Conexion();
            conexion.conectar();
           JOptionPane.showMessageDialog(null, "Conexion exitosa");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "No se puedo realizar la conexion" + ex);
        }
    }
}
