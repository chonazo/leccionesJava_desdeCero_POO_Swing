package views;

import Conexion.Conexion;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class Proveedor extends javax.swing.JPanel {

    Conexion instanciaConexionMysql = Conexion.getInstance();
    DefaultTableModel modelo;
    Object[] registro = new Object[]{};

    public Proveedor() {
        initComponents();
        IntStyles();
        listarProveedoresEnTabla();
        tablaproveedor.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaproveedor.getTableHeader().setOpaque(false);
        tablaproveedor.getTableHeader().setBackground(new Color(32, 136, 203));
        tablaproveedor.getTableHeader().setForeground(new Color(255, 255, 255));
        tablaproveedor.setRowHeight(25);
    }

    public void IntStyles() {

        lblTitulo.putClientProperty("FlatLaf.style", "font: bold $h1.regular.font");
        lblTitulo.setForeground(Color.blue);

        lblrazonsocial.putClientProperty("FlatLaf.styleClass", "large");
        lblrazonsocial.setForeground(Color.black);

        lblruc.putClientProperty("FlatLaf.styleClass", "large");
        lblruc.setForeground(Color.black);

        lbldireccion.putClientProperty("FlatLaf.styleClass", "large");
        lbldireccion.setForeground(Color.black);

        lblcontacto.putClientProperty("FlatLaf.styleClass", "large");
        lblcontacto.setForeground(Color.black);

        lbltelefono.putClientProperty("FlatLaf.styleClass", "large");
        lbltelefono.setForeground(Color.black);

        lblmodificar.putClientProperty("FlatLaf.styleClass", "large");
        lblmodificar.setForeground(Color.black);

        lblbuscar.putClientProperty("FlatLaf.styleClass", "large");
        lblbuscar.setForeground(Color.black);

    }

    public void limpiar() {
        txtrazonsocial.setText("");
        txtruc.setText("");
        txtdireccion.setText("");
        txtcontacto.setText("");
        txttelefono.setText("");
    }

    public void listarProveedoresEnTabla() {

        try {
            modelo = new DefaultTableModel();
            tablaproveedor.setModel(modelo);
            modelo.addColumn("Id");
            modelo.addColumn("Razon Social");
            modelo.addColumn("Ruc");
            modelo.addColumn("Direccion");
            modelo.addColumn("Contacto");
            modelo.addColumn("Telefono");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            Statement leer = conexionMusql.createStatement();
            ResultSet rs = leer.executeQuery("select * from proveedor");

            int fila = 0;
            while (rs.next()) {
                modelo.addRow(registro);
                modelo.setValueAt(rs.getString("id_proveedor"), fila, 0);
                modelo.setValueAt(rs.getString("razon_social"), fila, 1);
                modelo.setValueAt(rs.getString("ruc"), fila, 2);
                modelo.setValueAt(rs.getString("direccion"), fila, 3);
                modelo.setValueAt(rs.getString("contacto"), fila, 4);
                modelo.setValueAt(rs.getString("telefono"), fila, 5);
                fila++;

            }

        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    public void buscar() {

        try {
            modelo = new DefaultTableModel();
            tablaproveedor.setModel(modelo);
            modelo.addColumn("Id");
            modelo.addColumn("Razon Social");
            modelo.addColumn("Ruc");
            modelo.addColumn("Direccion");
            modelo.addColumn("Contacto");
            modelo.addColumn("Telefono");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            Statement leer = conexionMusql.createStatement();
            ResultSet rs = leer.executeQuery("select * from proveedor where razon_social like '" + txtbuscar.getText() + "%'");

            int fila = 0;
            while (rs.next()) {
                modelo.addRow(registro);
                modelo.setValueAt(rs.getString("id_proveedor"), fila, 0);
                modelo.setValueAt(rs.getString("razon_social"), fila, 1);
                modelo.setValueAt(rs.getString("ruc"), fila, 2);
                modelo.setValueAt(rs.getString("direccion"), fila, 3);
                modelo.setValueAt(rs.getString("contacto"), fila, 4);
                modelo.setValueAt(rs.getString("telefono"), fila, 5);
                fila++;

            }

        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaproveedor = new javax.swing.JTable();
        lbltelefono = new javax.swing.JLabel();
        lblrazonsocial = new javax.swing.JLabel();
        lblruc = new javax.swing.JLabel();
        lbldireccion = new javax.swing.JLabel();
        lblcontacto = new javax.swing.JLabel();
        txttelefono = new javax.swing.JTextField();
        txtrazonsocial = new javax.swing.JTextField();
        txtruc = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        txtcontacto = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        lblbuscar = new javax.swing.JLabel();
        txtmodificar = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        lblmodificar = new javax.swing.JLabel();
        txtbuscar = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setText("Proveedores");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, 307, 45));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 255));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 50, 144, 10));

        tablaproveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tablaproveedor.setFocusable(false);
        tablaproveedor.setRowHeight(25);
        tablaproveedor.setSelectionBackground(new java.awt.Color(232, 57, 95));
        tablaproveedor.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tablaproveedor.getTableHeader().setReorderingAllowed(false);
        tablaproveedor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaproveedorMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaproveedor);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 640, 340));

        lbltelefono.setText("Telefono");
        jPanel1.add(lbltelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 240, 70, 20));

        lblrazonsocial.setText("R. Social");
        jPanel1.add(lblrazonsocial, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 80, 70, 20));

        lblruc.setText("Ruc");
        jPanel1.add(lblruc, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 120, 50, 20));

        lbldireccion.setText("Direccion");
        jPanel1.add(lbldireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 160, 70, 20));

        lblcontacto.setText("Contacto");
        jPanel1.add(lblcontacto, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 200, 70, 20));
        jPanel1.add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 240, 180, -1));
        jPanel1.add(txtrazonsocial, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 80, 180, -1));
        jPanel1.add(txtruc, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 120, 180, -1));
        jPanel1.add(txtdireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 160, 180, -1));
        jPanel1.add(txtcontacto, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 200, 180, -1));

        jButton1.setBackground(new java.awt.Color(0, 153, 153));
        jButton1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Registrar");
        jButton1.setBorderPainted(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 290, 150, 40));

        lblbuscar.setText("Digite la R. Social del proveedor");
        jPanel1.add(lblbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 430, 210, 30));
        jPanel1.add(txtmodificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 430, 60, 30));

        jButton5.setBackground(new java.awt.Color(51, 153, 255));
        jButton5.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Editar");
        jButton5.setBorderPainted(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 430, 130, 30));

        lblmodificar.setText("Digite el ID a modificar");
        jPanel1.add(lblmodificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 150, 30));
        jPanel1.add(txtbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 430, 140, 30));

        jButton6.setBackground(new java.awt.Color(0, 102, 153));
        jButton6.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Buscar");
        jButton6.setBorderPainted(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 430, 130, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 950, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 483, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tablaproveedorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaproveedorMouseClicked

        txtrazonsocial.setText(modelo.getValueAt(tablaproveedor.getSelectedRow(), 1).toString());
        txtruc.setText(modelo.getValueAt(tablaproveedor.getSelectedRow(), 2).toString());
        txtdireccion.setText(modelo.getValueAt(tablaproveedor.getSelectedRow(), 3).toString());
        txtcontacto.setText(modelo.getValueAt(tablaproveedor.getSelectedRow(), 4).toString());
        txttelefono.setText(modelo.getValueAt(tablaproveedor.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_tablaproveedorMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {

            if (txtrazonsocial.getText().equals("") || txtruc.getText().equals("") || txtdireccion.equals("") || txtcontacto.equals("") || txttelefono.equals("")) {
                JOptionPane.showMessageDialog(null, "Para registrar proveedores no puede dejar casillas vacias");
            } else {

                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement insertar = conexionMusql.prepareStatement("insert into proveedor(razon_social,ruc,direccion,contacto,telefono)values(?,?,?,?,?)");

                insertar.setString(1, txtrazonsocial.getText());
                insertar.setString(2, txtruc.getText());
                insertar.setString(3, txtdireccion.getText());
                insertar.setString(4, txtcontacto.getText());
                insertar.setString(5, txttelefono.getText());

                int res = insertar.executeUpdate();

                if (res > 0) {
                    JOptionPane.showMessageDialog(null, "Registro completado correctamente");
                } else {
                    JOptionPane.showMessageDialog(null, "Error.. No se realizo el registro");
                }

                limpiar();
                instanciaConexionMysql.cerrarConexion();
            }

        } catch (SQLException e) {
            System.out.println("Error btnRegistrar " + e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if (txtmodificar.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Las casillas de Subred e IP no pueden quedar vacio");
        } else {
            try {
                String mod = txtmodificar.getText().trim();

                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement modificar = conexionMusql.prepareStatement("UPDATE proveedor set razon_social = ?, ruc = ?, direccion = ?, contacto = ?, telefono = ? where id_proveedor ='" + mod + "'");

                modificar.setString(1, txtrazonsocial.getText().trim());
                modificar.setString(2, txtruc.getText().trim());
                modificar.setString(3, txtdireccion.getText().trim());
                modificar.setString(4, txtcontacto.getText().trim());
                modificar.setString(5, txttelefono.getText().trim());

                modificar.executeUpdate();

                if (modificar.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(null, "Datos actualizados");
                } else {
                    JOptionPane.showMessageDialog(null, "Error Datos no actualizados");
                }

                instanciaConexionMysql.cerrarConexion();
            } catch (NumberFormatException | SQLException e) {

                System.out.println("error de update" + e);
            }
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        buscar();
    }//GEN-LAST:event_jButton6ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblbuscar;
    private javax.swing.JLabel lblcontacto;
    private javax.swing.JLabel lbldireccion;
    private javax.swing.JLabel lblmodificar;
    private javax.swing.JLabel lblrazonsocial;
    private javax.swing.JLabel lblruc;
    private javax.swing.JLabel lbltelefono;
    private javax.swing.JTable tablaproveedor;
    private javax.swing.JTextField txtbuscar;
    private javax.swing.JTextField txtcontacto;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtmodificar;
    private javax.swing.JTextField txtrazonsocial;
    private javax.swing.JTextField txtruc;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
