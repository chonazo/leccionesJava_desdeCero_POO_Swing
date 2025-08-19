package interfaces;

import dao.Conexion;
import java.sql.*;
import javax.swing.JOptionPane;

public class DAOEmpleadoImplementacion implements DAOEmpleado {

    Conexion conexion = Conexion.getInstance();

    @Override
    public void registrar(Empleado empleado) {
        try {
            Connection conectar = conexion.conectar();

            PreparedStatement insertar = conectar.prepareStatement("insert into empleados values(?,?)");

            insertar.setInt(1, empleado.getId());
            insertar.setString(2, empleado.getNombre());
            insertar.executeUpdate();
            conexion.cerrarConexion();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public void modificar(Empleado empleado) {
        try {
            Connection conectar = conexion.conectar();

            PreparedStatement modificar = conectar.prepareStatement("update empleados set nombre=? where id=?");

            modificar.setString(1, empleado.getNombre());
            modificar.setInt(2, empleado.getId());
            modificar.executeUpdate();
            conexion.cerrarConexion();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @Override
    public void eliminar(Empleado empleado) {
        try {
            Connection conectar = conexion.conectar();

            PreparedStatement eliminar = conectar.prepareStatement("delete from empleados where id=?");

            eliminar.setInt(1, empleado.getId());
            eliminar.executeUpdate();
            conexion.cerrarConexion();
        } catch (SQLException e) {
            System.out.println(e);
        }

    }

    @Override
    public void buscar(Empleado empleado) {
        try {
            Connection conectar = conexion.conectar();

            PreparedStatement buscar = conectar.prepareStatement("select * from empleados where id=?");

            buscar.setInt(1, empleado.getId());
            ResultSet consulta = buscar.executeQuery();

            if (consulta.next()) {
                empleado.setId(Integer.parseInt(consulta.getString("id")));
                empleado.setNombre(consulta.getString("nombre"));
            }
            conexion.cerrarConexion();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
