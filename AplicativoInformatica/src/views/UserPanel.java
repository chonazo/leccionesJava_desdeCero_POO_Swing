package views;

import Conexion.Conexion;
import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class UserPanel extends javax.swing.JPanel {

   Conexion instanciaConexionMysql = Conexion.getInstance();
    DefaultTableModel modelo;
    Object[] registro = new Object[]{};

    public UserPanel() {
        initComponents();
        IntStyles();
        listarUserTabla();
        tablauser.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablauser.getTableHeader().setOpaque(false);
        tablauser.getTableHeader().setBackground(new Color(32, 136, 203));
        tablauser.getTableHeader().setForeground(new Color(255, 255, 255));
        tablauser.setRowHeight(25);
    }

    public void IntStyles() {

        lblTitulo.putClientProperty("FlatLaf.style", "font: bold $h1.regular.font");
        lblTitulo.setForeground(Color.blue);

        lblnombre.putClientProperty("FlatLaf.styleClass", "large");
        lblnombre.setForeground(Color.black);

        lblapellido.putClientProperty("FlatLaf.styleClass", "large");
        lblapellido.setForeground(Color.black);

        lblusuario.putClientProperty("FlatLaf.styleClass", "large");
        lblusuario.setForeground(Color.black);

        lblpass.putClientProperty("FlatLaf.styleClass", "large");
        lblpass.setForeground(Color.black);
       
        lblmodificar.putClientProperty("FlatLaf.styleClass", "large");
        lblmodificar.setForeground(Color.black);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblnombre = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblapellido = new javax.swing.JLabel();
        lblusuario = new javax.swing.JLabel();
        lblpass = new javax.swing.JLabel();
        btnregistrar = new javax.swing.JButton();
        txtuser = new javax.swing.JTextField();
        txtapellido = new javax.swing.JTextField();
        txtpass = new javax.swing.JTextField();
        txtnombre = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablauser = new javax.swing.JTable();
        lblmodificar = new javax.swing.JLabel();
        txtmodificar = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setText("Agregar usuarios ");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 23, 307, 45));

        lblnombre.setText("Nombre: ");
        jPanel1.add(lblnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 100, 80, 27));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 255));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 74, 197, 10));

        lblapellido.setText("Apellido:");
        jPanel1.add(lblapellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 150, 80, 30));

        lblusuario.setText("Usuario:");
        jPanel1.add(lblusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 200, 80, 30));

        lblpass.setText("Password");
        jPanel1.add(lblpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 250, 80, 30));

        btnregistrar.setBackground(new java.awt.Color(0, 153, 153));
        btnregistrar.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnregistrar.setForeground(new java.awt.Color(255, 255, 255));
        btnregistrar.setText("REGISTRAR");
        btnregistrar.setBorderPainted(false);
        btnregistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnregistrar.setFocusPainted(false);
        btnregistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarActionPerformed(evt);
            }
        });
        jPanel1.add(btnregistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 320, 168, 44));
        jPanel1.add(txtuser, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 200, 240, 30));
        jPanel1.add(txtapellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 150, 240, 30));
        jPanel1.add(txtpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 250, 240, 30));
        jPanel1.add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 100, 240, 30));

        tablauser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tablauser.setFocusable(false);
        tablauser.setRowHeight(25);
        tablauser.setSelectionBackground(new java.awt.Color(232, 57, 95));
        tablauser.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tablauser.getTableHeader().setReorderingAllowed(false);
        tablauser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablauserMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablauser);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 560, 180));

        lblmodificar.setText("Digite el ID a modificar");
        jPanel1.add(lblmodificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 150, 30));
        jPanel1.add(txtmodificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 60, 30));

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
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 310, 130, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 943, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 448, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    public void limpiar() {
        txtnombre.setText("");
        txtapellido.setText("");
        txtuser.setText("");
        txtpass.setText("");
    }
    
    public void listarUserTabla() {

        try {
            modelo = new DefaultTableModel();
            tablauser.setModel(modelo);
            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Apellido");
            modelo.addColumn("UserName");
            modelo.addColumn("Password");
            

            Connection conexionMusql = instanciaConexionMysql.conectar();

            Statement leer = conexionMusql.createStatement();
            ResultSet rs = leer.executeQuery("select * from usuarios");

            int fila = 0;
            while (rs.next()) {
                modelo.addRow(registro);
                modelo.setValueAt(rs.getString("id"), fila, 0);
                modelo.setValueAt(rs.getString("nombres"), fila, 1);
                modelo.setValueAt(rs.getString("apellido"), fila, 2);
                modelo.setValueAt(rs.getString("username"), fila, 3);
                modelo.setValueAt(rs.getString("passwords"), fila, 4);
                
                fila++;

            }

        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }
    
    
    
    private void btnregistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarActionPerformed

        try {

            if (txtnombre.getText().equals("") || txtapellido.getText().equals("") || txtpass.equals("") || txtuser.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Para registrar no puede dejar casillas vacias");
            } else {
                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement insertar = conexionMusql.prepareStatement("insert into usuarios(nombres,apellido,username,passwords)values(?,?,?,?)");
                insertar.setString(1, txtnombre.getText());
                insertar.setString(2, txtapellido.getText());
                insertar.setString(3, txtuser.getText());
                insertar.setString(4, txtpass.getText());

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
    }//GEN-LAST:event_btnregistrarActionPerformed

    private void tablauserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablauserMouseClicked

        txtnombre.setText(modelo.getValueAt(tablauser.getSelectedRow(), 1).toString());
        txtapellido.setText(modelo.getValueAt(tablauser.getSelectedRow(), 2).toString());
        txtuser.setText(modelo.getValueAt(tablauser.getSelectedRow(), 3).toString());
        txtpass.setText(modelo.getValueAt(tablauser.getSelectedRow(), 4).toString());
        
    }//GEN-LAST:event_tablauserMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if (txtmodificar.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Las casillas de Subred e IP no pueden quedar vacio");
        } else {
            try {
                String mod = txtmodificar.getText().trim();

                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement modificar = conexionMusql.prepareStatement("UPDATE usuarios set nombres = ?, apellido = ?, username = ?, passwords = ?where id='" + mod + "'");

                modificar.setString(1, txtnombre.getText().trim());
                modificar.setString(2, txtapellido.getText().trim());
                modificar.setString(3, txtuser.getText().trim());
                modificar.setString(4, txtpass.getText().trim());
                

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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnregistrar;
    private javax.swing.JButton jButton5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblapellido;
    private javax.swing.JLabel lblmodificar;
    private javax.swing.JLabel lblnombre;
    private javax.swing.JLabel lblpass;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tablauser;
    private javax.swing.JTextField txtapellido;
    private javax.swing.JTextField txtmodificar;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txtpass;
    private javax.swing.JTextField txtuser;
    // End of variables declaration//GEN-END:variables
}
