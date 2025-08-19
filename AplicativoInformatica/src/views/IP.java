package views;

import Conexion.Conexion;
import java.awt.Color;
import java.awt.Font;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class IP extends javax.swing.JPanel {

    Conexion instanciaConexionMysql = Conexion.getInstance();
    DefaultTableModel modelo;
    Object[] registro = new Object[]{};

    public IP() {
        initComponents();
        IntStyles();

        tablaip.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaip.getTableHeader().setOpaque(false);
        tablaip.getTableHeader().setBackground(new Color(32, 136, 203));
        tablaip.getTableHeader().setForeground(new Color(255, 255, 255));
        tablaip.setRowHeight(25);

    }

    public void limpiar() {

        txtsucursal.setText("");
        txtseccion.setText("");
        txtnequipo.setText("");
        txtparte1.setText("");
        txtparte2.setText("");
        txtsubred.setText("");
        txthost.setText("");

    }

    public void limpiasBuscar() {
        txtbip.setText("");
        txtbsubred.setText("");
        txtbsucursal.setText("");
    }

    public void buscarIpSucursales() {

        try {
            modelo = new DefaultTableModel();
            tablaip.setModel(modelo);
            modelo.addColumn("SUCURSAL");
            modelo.addColumn("SECCION");
            modelo.addColumn("No. EQUIPO");
            modelo.addColumn("IP EQUIPOS");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            if (!lblbsucursal.getText().isEmpty()) {
                Statement leer = conexionMusql.createStatement();
                ResultSet rs = leer.executeQuery("select sucursal,seccion,nombre_equipo,concat(parte1,'.',parte2 ,'.',subred ,'.',host1) as 'Ip equipos' "
                        + "from direccion_ip where sucursal like '%" + txtbsucursal.getText() + "%'");
                int fila = 0;
                while (rs.next()) {
                    modelo.addRow(registro);
                    modelo.setValueAt(rs.getString("sucursal"), fila, 0);
                    modelo.setValueAt(rs.getString("seccion"), fila, 1);
                    modelo.setValueAt(rs.getString("nombre_equipo"), fila, 2);
                    modelo.setValueAt(rs.getString("Ip equipos"), fila, 3);
                    fila++;

                }
            }
            limpiasBuscar();
        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    public void buscarIp() {

        try {
            modelo = new DefaultTableModel();
            tablaip.setModel(modelo);
            modelo.addColumn("SUCURSAL");
            modelo.addColumn("SECCION");
            modelo.addColumn("No. EQUIPO");
            modelo.addColumn("IP EQUIPOS");

            Connection conexionMusql = instanciaConexionMysql.conectar();
            
           
                Statement leer = conexionMusql.createStatement();
                ResultSet rs = leer.executeQuery("select sucursal,seccion,nombre_equipo,concat(parte1,'.',parte2 ,'.',subred ,'.',host1) as 'Ip equipos' \n"
                        + "from direccion_ip where subred like'%" + txtbsubred.getText() + "%' and host1 like '%" + txtbip.getText() + "%'");

                int fila = 0;
                while (rs.next()) {
                    modelo.addRow(registro);
                    modelo.setValueAt(rs.getString("sucursal"), fila, 0);
                    modelo.setValueAt(rs.getString("seccion"), fila, 1);
                    modelo.setValueAt(rs.getString("nombre_equipo"), fila, 2);
                    modelo.setValueAt(rs.getString("Ip equipos"), fila, 3);
                    fila++;

                }
            
            limpiasBuscar();
        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    public void IntStyles() {

        lblTitulo.putClientProperty("FlatLaf.style", "font: bold $h1.regular.font");
        lblTitulo.setForeground(Color.blue);

        lblsucursal.putClientProperty("FlatLaf.styleClass", "large");
        lblsucursal.setForeground(Color.black);

        lblseccion.putClientProperty("FlatLaf.styleClass", "large");
        lblseccion.setForeground(Color.black);

        lblnequipo.putClientProperty("FlatLaf.styleClass", "large");
        lblnequipo.setForeground(Color.black);

        lblparte1.putClientProperty("FlatLaf.styleClass", "large");
        lblparte1.setForeground(Color.black);

        lblparte2.putClientProperty("FlatLaf.styleClass", "large");
        lblparte2.setForeground(Color.black);

        lblhost.putClientProperty("FlatLaf.styleClass", "large");
        lblhost.setForeground(Color.black);

        lblip.putClientProperty("FlatLaf.styleClass", "large");
        lblip.setForeground(Color.black);

        lblbsucursal.putClientProperty("FlatLaf.styleClass", "large");
        lblbsucursal.setForeground(Color.black);

        lblbuscarip.putClientProperty("FlatLaf.styleClass", "large");
        lblbuscarip.setForeground(Color.black);

        lblbip.putClientProperty("FlatLaf.styleClass", "large");
        lblbip.setForeground(Color.black);

        lblbsub.putClientProperty("FlatLaf.styleClass", "large");
        lblbsub.setForeground(Color.black);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaip = new javax.swing.JTable();
        lblbsucursal = new javax.swing.JLabel();
        txtbsucursal = new javax.swing.JTextField();
        lblnequipo = new javax.swing.JLabel();
        txtnequipo = new javax.swing.JTextField();
        txtseccion = new javax.swing.JTextField();
        lblseccion = new javax.swing.JLabel();
        lblparte1 = new javax.swing.JLabel();
        txtparte1 = new javax.swing.JTextField();
        txtparte2 = new javax.swing.JTextField();
        lblparte2 = new javax.swing.JLabel();
        txtsubred = new javax.swing.JTextField();
        lblhost = new javax.swing.JLabel();
        lblip = new javax.swing.JLabel();
        txthost = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        txtsucursal = new javax.swing.JTextField();
        lblbuscarip = new javax.swing.JLabel();
        lblsucursal = new javax.swing.JLabel();
        txtbsubred = new javax.swing.JTextField();
        txtbip = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        lblbip = new javax.swing.JLabel();
        lblbsub = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(916, 414));

        jPanel1.setPreferredSize(new java.awt.Dimension(910, 600));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setText("Direccion IP");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 6, 307, 45));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 255));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 57, 144, 10));

        tablaip.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tablaip.setFocusable(false);
        tablaip.setRowHeight(25);
        tablaip.setSelectionBackground(new java.awt.Color(232, 57, 95));
        tablaip.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tablaip.getTableHeader().setReorderingAllowed(false);
        tablaip.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaipMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaip);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 660, 340));

        lblbsucursal.setText("Sucursal");
        jPanel1.add(lblbsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 60, 30));
        jPanel1.add(txtbsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 150, 30));

        lblnequipo.setText("N. Equipo");
        jPanel1.add(lblnequipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 200, 80, 20));
        jPanel1.add(txtnequipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 200, 150, -1));
        jPanel1.add(txtseccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 160, 150, -1));

        lblseccion.setText("Seccion");
        jPanel1.add(lblseccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 160, 80, 20));

        lblparte1.setText("Parte1");
        jPanel1.add(lblparte1, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 240, 80, 20));
        jPanel1.add(txtparte1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 240, 60, -1));
        jPanel1.add(txtparte2, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 280, 60, -1));

        lblparte2.setText("Parte2");
        jPanel1.add(lblparte2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 280, 80, 20));
        jPanel1.add(txtsubred, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 320, 60, -1));

        lblhost.setText("Sub Red");
        jPanel1.add(lblhost, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 320, 80, 20));

        lblip.setText("Host");
        jPanel1.add(lblip, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 360, 80, 20));

        txthost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txthostActionPerformed(evt);
            }
        });
        jPanel1.add(txthost, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 360, 60, -1));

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
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 400, 150, 40));
        jPanel1.add(txtsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 120, 150, -1));

        lblbuscarip.setText("Buscar por  IP");
        jPanel1.add(lblbuscarip, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, 100, 20));

        lblsucursal.setText("Sucursal");
        jPanel1.add(lblsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 120, 80, 20));
        jPanel1.add(txtbsubred, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 480, 60, -1));

        txtbip.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtbipActionPerformed(evt);
            }
        });
        jPanel1.add(txtbip, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 480, 60, -1));

        jButton4.setBackground(new java.awt.Color(0, 102, 102));
        jButton4.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Buscar por sucursal");
        jButton4.setBorderPainted(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 84, 190, 30));

        lblbip.setText("Host");
        jPanel1.add(lblbip, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 510, 60, -1));

        lblbsub.setText("Subred");
        jPanel1.add(lblbsub, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 510, 60, -1));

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
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 480, 130, 30));

        jButton6.setBackground(new java.awt.Color(0, 102, 153));
        jButton6.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Buscar por Ip");
        jButton6.setBorderPainted(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 480, 130, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 928, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txthostActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txthostActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txthostActionPerformed

    private void txtbipActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbipActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbipActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {

            if (txtsucursal.getText().equals("") || txtseccion.getText().equals("") || txtnequipo.equals("")) {
                JOptionPane.showMessageDialog(null, "Para registrar no puede dejar casillas vacias");
            } else {

                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement insertar = conexionMusql.prepareStatement("insert into direccion_ip (sucursal,seccion,nombre_equipo,parte1,parte2,subred,host1) values(?,?,?,?,?,?,?)");

                insertar.setString(1, txtsucursal.getText());
                insertar.setString(2, txtseccion.getText());
                insertar.setString(3, txtnequipo.getText());
                insertar.setInt(4, Integer.parseInt(txtparte1.getText()));
                insertar.setInt(5, Integer.parseInt(txtparte2.getText()));
                insertar.setInt(6, Integer.parseInt(txtsubred.getText()));
                insertar.setInt(7, Integer.parseInt(txthost.getText()));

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

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        buscarIpSucursales();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        buscarIp();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void tablaipMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaipMouseClicked
        /* int codigo = Integer.parseInt((String) modelo.getValueAt(tablaip.getSelectedRow(), 3).toString());
        txtparte1.setText(""+codigo); usar este codigo para registros de tipo Integer*/
        txtsucursal.setText(modelo.getValueAt(tablaip.getSelectedRow(), 0).toString());
        txtseccion.setText(modelo.getValueAt(tablaip.getSelectedRow(), 1).toString());
        txtnequipo.setText(modelo.getValueAt(tablaip.getSelectedRow(), 2).toString());
        String auxIp = modelo.getValueAt(tablaip.getSelectedRow(), 3).toString();
        //convertir el string a String[] usando como separador el punto(.) usar codigo si los registros a mostrar estan concatenados 
        String separador = Pattern.quote(".");
        String[] parts = auxIp.trim().split(separador);
        txtparte1.setText(parts[0]);
        txtparte2.setText(parts[1]);
        txtsubred.setText(parts[2]);
        txthost.setText(parts[3]);

    }//GEN-LAST:event_tablaipMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if (txtbsubred.getText().equals("") || txtbip.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Las casillas de Subred e IP no pueden quedar vacio");
        } else {
            try {
                String subred = txtbsubred.getText().trim();
                String ip = txtbip.getText().trim();
                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement modificar = conexionMusql.prepareStatement("UPDATE direccion_ip set sucursal = ?, seccion = ?, nombre_equipo = ?, parte1 = ?, parte2 = ?, subred = ?, host1 = ? where subred ='" + subred + "'and host1 ='" + ip + "'");

                modificar.setString(1, txtsucursal.getText().trim());
                modificar.setString(2, txtseccion.getText().trim());
                modificar.setString(3, txtnequipo.getText().trim());
                modificar.setInt(4, Integer.parseInt(txtparte1.getText().trim()));
                modificar.setInt(5, Integer.parseInt(txtparte2.getText().trim()));
                modificar.setInt(6, Integer.parseInt(txtsubred.getText().trim()));
                modificar.setInt(7, Integer.parseInt(txthost.getText().trim()));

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
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblbip;
    private javax.swing.JLabel lblbsub;
    private javax.swing.JLabel lblbsucursal;
    private javax.swing.JLabel lblbuscarip;
    private javax.swing.JLabel lblhost;
    private javax.swing.JLabel lblip;
    private javax.swing.JLabel lblnequipo;
    private javax.swing.JLabel lblparte1;
    private javax.swing.JLabel lblparte2;
    private javax.swing.JLabel lblseccion;
    private javax.swing.JLabel lblsucursal;
    private javax.swing.JTable tablaip;
    private javax.swing.JTextField txtbip;
    private javax.swing.JTextField txtbsubred;
    private javax.swing.JTextField txtbsucursal;
    private javax.swing.JTextField txthost;
    private javax.swing.JTextField txtnequipo;
    private javax.swing.JTextField txtparte1;
    private javax.swing.JTextField txtparte2;
    private javax.swing.JTextField txtseccion;
    private javax.swing.JTextField txtsubred;
    private javax.swing.JTextField txtsucursal;
    // End of variables declaration//GEN-END:variables
}
