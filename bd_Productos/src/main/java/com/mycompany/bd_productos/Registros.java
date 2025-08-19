package com.mycompany.bd_productos;

import java.awt.HeadlessException;
import java.sql.*;
import javax.swing.JOptionPane;

public class Registros extends javax.swing.JFrame {

    Conexion conectar = Conexion.getInstance();

    public Registros() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Registro a BD");
        this.setSize(730, 450);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        txt_telefono = new javax.swing.JTextField();
        btn_registrar2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        cbo_facultad = new javax.swing.JComboBox<String>();
        btn_registrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        informacion = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        txt_buscar = new javax.swing.JTextField();
        btn_buscar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        informacion1 = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        txt_buscar1 = new javax.swing.JTextField();
        btn_buscar1 = new javax.swing.JButton();
        bnt_modificar = new javax.swing.JButton();
        btn_eliminar = new javax.swing.JButton();
        btn_verificar = new javax.swing.JButton();
        btn_consultar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Digite el nombre:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Digite su telefono:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, 30));

        txt_nombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nombreActionPerformed(evt);
            }
        });
        getContentPane().add(txt_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 10, 260, 30));
        getContentPane().add(txt_telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 50, 160, 30));

        btn_registrar2.setText("Registrar Datos");
        btn_registrar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar2ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_registrar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 10, 120, 40));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Digite su facultad:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, -1, 30));

        cbo_facultad.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Facultad", "Ingenieria de Sistemas", "Ingenieria Civil", "Ingenieria Industrial", "Ingenieria Quimica", "Ingenieria Electronica" }));
        getContentPane().add(cbo_facultad, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 190, 30));

        btn_registrar.setText("Actualizar");
        btn_registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_registrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 90, 120, 40));

        informacion.setColumns(20);
        informacion.setRows(5);
        jScrollPane1.setViewportView(informacion);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 510, 170));

        jLabel4.setText("Digite el id para buscar");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 180, 160, 20));
        getContentPane().add(txt_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 210, 130, -1));

        btn_buscar.setText("Buscar");
        btn_buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_buscarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 250, 100, -1));

        informacion1.setColumns(20);
        informacion1.setRows(5);
        jScrollPane2.setViewportView(informacion1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 510, 170));

        jLabel5.setText("Digite el id para buscar");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 180, 160, 20));
        getContentPane().add(txt_buscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 210, 130, -1));

        btn_buscar1.setText("Buscar");
        btn_buscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_buscar1ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_buscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 250, 100, -1));

        bnt_modificar.setText("Modificar");
        bnt_modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bnt_modificarActionPerformed(evt);
            }
        });
        getContentPane().add(bnt_modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 350, 120, 40));

        btn_eliminar.setText("Eliminar");
        btn_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 350, 120, 40));

        btn_verificar.setText("Ver si hay datos");
        btn_verificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_verificarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_verificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 350, 120, 40));

        btn_consultar.setText("Consultar");
        btn_consultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_consultarActionPerformed(evt);
            }
        });
        getContentPane().add(btn_consultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, 130, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_nombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_nombreActionPerformed

    private void btn_registrar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar2ActionPerformed
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement insertar = conexion.prepareStatement("INSERT INTO empleados VALUES(?,?,?,?)");
            insertar.setString(1, "0");
            insertar.setString(2, txt_nombre.getText().trim());
            insertar.setString(3, txt_telefono.getText().trim());
            insertar.setString(4, cbo_facultad.getSelectedItem().toString());
            insertar.executeUpdate();
            JOptionPane.showMessageDialog(null, "DATOS REGISTRADOS");
            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_registrar2ActionPerformed

    private void btn_registrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrarActionPerformed
        txt_nombre.setText("");
        txt_telefono.setText("");
    }//GEN-LAST:event_btn_registrarActionPerformed

    private void btn_buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_buscarActionPerformed
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement buscar = conexion.prepareStatement("SELECT * FROM empleados WHERE id = ?");
            buscar.setString(1, txt_buscar.getText().trim());

            ResultSet consulta = buscar.executeQuery();
            while (consulta.next()) {
                txt_nombre.setText(consulta.getString(2));//puede ser por nombre de columna ""
                txt_telefono.setText(consulta.getString(3));//puede ser por nombre de columna ""
                cbo_facultad.setSelectedItem(consulta.getString(4));//puede ser por nombre de columna ""
            }
            JOptionPane.showMessageDialog(null, "Datos Encontrados");
            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_buscarActionPerformed

    private void btn_buscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_buscar1ActionPerformed
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement buscar = conexion.prepareStatement("SELECT * FROM empleados WHERE id = ?");
            buscar.setString(1, txt_buscar.getText().trim());

            ResultSet consulta = buscar.executeQuery();
            while (consulta.next()) {
                txt_nombre.setText(consulta.getString(2));//puede ser por nombre de columna ""
                txt_telefono.setText(consulta.getString(3));//puede ser por nombre de columna ""
                cbo_facultad.setSelectedItem(consulta.getString(4));//puede ser por nombre de columna ""
            }
            JOptionPane.showMessageDialog(null, "Datos Encontrados");
            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_buscar1ActionPerformed

    private void bnt_modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bnt_modificarActionPerformed
        try {
            Connection conexion = conectar.conectar();

            String ID = txt_buscar.getText().trim();
            PreparedStatement modificar = conexion.prepareStatement("UPDATE empleados SET nombre = ?, telefono = ?, profesion = ? WHERE id =" + ID);

            modificar.setString(1, txt_nombre.getText().trim());
            modificar.setString(2, txt_telefono.getText().trim());
            modificar.setString(3, cbo_facultad.getSelectedItem().toString());
            modificar.executeUpdate();
            JOptionPane.showMessageDialog(null, "ACTUALIZACION COMPLETADA");

            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_bnt_modificarActionPerformed

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement eliminar = conexion.prepareStatement("DELETE FROM empleados WHERE id=?");

            eliminar.setString(1, txt_buscar.getText().trim());
            eliminar.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro eliminado");

            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void btn_verificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_verificarActionPerformed
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement seleccionar = conexion.prepareStatement("SELECT * FROM empleados");

            ResultSet consulta = seleccionar.executeQuery();
            if (consulta.next()) {
                JOptionPane.showMessageDialog(null, "EXISTEN DATOS");
            } else {
                JOptionPane.showMessageDialog(null, "NO EXISTEN DATOS");
            }
            conectar.cerrarConexion();
        } catch (SQLException | HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_verificarActionPerformed

    private void btn_consultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_consultarActionPerformed
        informacion.setText("");
        try {
            Connection conexion = conectar.conectar();
            PreparedStatement seleccionar = conexion.prepareStatement("SELECT * FROM empleados");

            ResultSet consulta = seleccionar.executeQuery();
            while (consulta.next()) {

                informacion.append(consulta.getString(1));
                informacion.append("    ");
                informacion.append(consulta.getString(2));
                informacion.append("    ");
                informacion.append(consulta.getString(3));
                informacion.append("    ");
                informacion.append(consulta.getString(4));
                informacion.append("\n");

            }

            conectar.cerrarConexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error" + e);
        }
    }//GEN-LAST:event_btn_consultarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Registros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registros().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bnt_modificar;
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_buscar1;
    private javax.swing.JButton btn_consultar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_registrar;
    private javax.swing.JButton btn_registrar2;
    private javax.swing.JButton btn_verificar;
    private javax.swing.JComboBox<String> cbo_facultad;
    private javax.swing.JTextArea informacion;
    private javax.swing.JTextArea informacion1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txt_buscar;
    private javax.swing.JTextField txt_buscar1;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JTextField txt_telefono;
    // End of variables declaration//GEN-END:variables
}
