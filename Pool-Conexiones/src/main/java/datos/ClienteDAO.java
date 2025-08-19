package datos;

import domain.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    Conexion instanciaMysql = Conexion.getInstance();
    private Connection conexionTransaccional;

    public ClienteDAO() {
    }

    public ClienteDAO(Connection conexionTransaccional) {
        this.conexionTransaccional = conexionTransaccional;
    }

    private static final String SQL_SELECT = "SELECT * FROM cliente";
    private static final String SQL_INSERT = "INSERT INTO cliente(nombre,apellido,email,telefono,saldo) VALUES(?,?,?,?,?)";
    private static final String SQL_UPDATE = "UPDATE cliente SET nombre=?, apellido=?, email=?, telefono=?, saldo=? WHERE id_cliente=?";
    private static final String SQL_DELETE = "DELETE FROM cliente WHERE id_cliente=?";

    public List<Cliente> listar() {//metodo para insertar
        //creamos las variables de coneccion y setenca y el arrayList
        Connection conexion = null;
        PreparedStatement consultaPreparada = null;
        ResultSet resultado = null;
        List<Cliente> clientes = new ArrayList<>();
        Cliente cliente; // instanciamos la clase cliente

        try {
            //conexion = instanciaMysql.conectar(); //conexion normal
            conexion = this.conexionTransaccional != null ? this.conexionTransaccional : instanciaMysql.conectar();
            consultaPreparada = conexion.prepareStatement(SQL_SELECT);
            resultado = consultaPreparada.executeQuery();

            while (resultado.next()) {//recorremos la tabla clientes mientras tenga datos 
                //revisamos estas tablas
                int idCliente = resultado.getInt("id_cliente");
                String nombre = resultado.getString("nombre");
                String apellido = resultado.getString("apellido");
                String email = resultado.getString("email");
                String telefono = resultado.getString("telefono");
                double saldo = resultado.getDouble("saldo");
                //lo caragamos en el arrayList
                cliente = new Cliente(idCliente, nombre, apellido, email, telefono, saldo);//
                clientes.add(cliente);
            }

        } catch (SQLException e) {
            System.out.println("listar() " + e);
        } finally {//cerramos las coneciones
            instanciaMysql.cerrarResultSet(resultado);
            instanciaMysql.cerrarStatement(consultaPreparada);
            if (this.conexionTransaccional == null) {
                instanciaMysql.desconectar(conexion);
            }
        }
        return clientes;
    }

    public int insertar(Cliente cliente) {//metodo para insertar

        Connection conexion = null;
        PreparedStatement consultaPreparada = null;
        int registros = 0;

        try {
            conexion = this.conexionTransaccional != null ? this.conexionTransaccional : instanciaMysql.conectar();
            consultaPreparada = conexion.prepareStatement(SQL_INSERT);

            consultaPreparada.setString(1, cliente.getNombre());
            consultaPreparada.setString(2, cliente.getApellido());
            consultaPreparada.setString(3, cliente.getEmail());
            consultaPreparada.setString(4, cliente.getTelefono());
            consultaPreparada.setDouble(5, cliente.getSaldo());
            registros = consultaPreparada.executeUpdate();

        } catch (SQLException e) {
            System.out.println("inserter() " + e);
        } finally {
            instanciaMysql.cerrarStatement(consultaPreparada);
            if (this.conexionTransaccional == null) {
                instanciaMysql.desconectar(conexion);
            }

        }
        return registros;
    }

    public int modificar(Cliente cliente) {//metodo para actualizar 

        Connection conexion = null;
        PreparedStatement consultaPreparada = null;
        int registros = 0;

        try {
            conexion = this.conexionTransaccional != null ? this.conexionTransaccional : instanciaMysql.conectar();
            consultaPreparada = conexion.prepareStatement(SQL_UPDATE);

            consultaPreparada.setString(1, cliente.getNombre());
            consultaPreparada.setString(2, cliente.getApellido());
            consultaPreparada.setString(3, cliente.getEmail());
            consultaPreparada.setString(4, cliente.getTelefono());
            consultaPreparada.setDouble(5, cliente.getSaldo());
            consultaPreparada.setInt(6, cliente.getIdCliente());
            registros = consultaPreparada.executeUpdate();

        } catch (SQLException e) {
            System.out.println("inserter() " + e);
        } finally {
            instanciaMysql.cerrarStatement(consultaPreparada);
            if (this.conexionTransaccional == null) {
                instanciaMysql.desconectar(conexion);
            }

        }
        return registros;
    }

    public int eliminar(Cliente cliente) {//metodo para eliminar

        Connection conexion = null;
        PreparedStatement consultaPreparada = null;
        int registros = 0;

        try {
            conexion = this.conexionTransaccional != null ? this.conexionTransaccional : instanciaMysql.conectar();
            consultaPreparada = conexion.prepareStatement(SQL_DELETE);

            consultaPreparada.setInt(1, cliente.getIdCliente());
            registros = consultaPreparada.executeUpdate();

        } catch (SQLException e) {
            System.out.println("inserter() " + e);
        } finally {
            instanciaMysql.cerrarStatement(consultaPreparada);
            if (this.conexionTransaccional == null) {
                instanciaMysql.desconectar(conexion);
            }

        }
        return registros;
    }

}
