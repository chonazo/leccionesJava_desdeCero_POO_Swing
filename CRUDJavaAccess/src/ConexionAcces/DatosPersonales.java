package ConexionAcces;

import java.sql.*;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DatosPersonales extends javax.swing.JFrame {

    public DatosPersonales() {
        initComponents();
        setSize(770, 450);
        setLocationRelativeTo(null);
        MostrarDatos();
        mostrarDatosTabla();
        limpiarTabla();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPersona = new javax.swing.JTable();
        btnModificar4 = new javax.swing.JButton();
        txtBuscar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(650, 360));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Ingreso de Datos Personales");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 250, 28));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Nombre");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 60, 20));
        getContentPane().add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 140, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Id Persona");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 60, -1));
        getContentPane().add(txtId, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 60, 80, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Cedula");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 60, 20));
        getContentPane().add(txtCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 140, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Edad");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 60, 20));
        getContentPane().add(txtEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 140, -1));

        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        getContentPane().add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 310, -1, 50));

        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, -1, 50));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Apellido");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 60, 20));
        getContentPane().add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, 140, -1));

        tblPersona.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblPersona.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPersonaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblPersona);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(252, 60, 470, 220));

        btnModificar4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnModificar4.setText("Modificar");
        btnModificar4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificar4ActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 310, -1, 50));

        txtBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtBuscar.setText("Buscar");
        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 310, 80, 50));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Eliminar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 310, -1, 50));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Falta ingresar ID");
            txtId.requestFocus();
        } else if (txtApellido.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Falta ingresar Apellido");
            txtId.requestFocus();
        } else if (txtCedula.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Falta ingresar Cedula");
            txtId.requestFocus();
        } else if (txtEdad.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Falta ingresar Edad");
            txtId.requestFocus();
        } else {
            try {
                Connection con1 = null;
                ConexionBase conectado = new ConexionBase();
                con1 = conectado.getConnection();
                Statement st = con1.createStatement();
                String SQLGuardar = "INSERT INTO PERSONA(id,nombre,apellido,cedula,edad)VALUES(?,?,?,?,?)";
                PreparedStatement pst = con1.prepareCall(SQLGuardar);
                pst.setInt(1, Integer.parseInt(txtId.getText()));
                pst.setString(2, txtNombre.getText());
                pst.setString(3, txtApellido.getText());
                pst.setInt(4, Integer.parseInt(txtCedula.getText()));
                pst.setInt(5, Integer.parseInt(txtEdad.getText()));
                int n = pst.executeUpdate();
                pst.close();
                if (n > 0) {
                    JOptionPane.showMessageDialog(null, "Datos Guardados Correctamente");
                    limpiarTabla();
                    MostrarDatos();
                    mostrarDatosTabla();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, " Error!! Los Datos no se guardaron Correctamente" + ex);
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        limpiarTabla();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tblPersonaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPersonaMouseClicked
        try {//para seleccionar con clic
            int fila = tblPersona.getSelectedRow();
            this.txtId.setText(tblPersona.getValueAt(fila, 0).toString());
            this.txtNombre.setText(tblPersona.getValueAt(fila, 1).toString());
            this.txtApellido.setText(tblPersona.getValueAt(fila, 2).toString());
            this.txtCedula.setText(tblPersona.getValueAt(fila, 3).toString());
            this.txtEdad.setText(tblPersona.getValueAt(fila, 4).toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, " Error!! al seleccionar los datos correctamente" + ex);
        }
    }//GEN-LAST:event_tblPersonaMouseClicked

    private void btnModificar4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificar4ActionPerformed
        int fila = this.tblPersona.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Para modificar un registro primero debe seleccionarlo");
        } else {
            try {
               Connection con2 = null;
               ConexionBase Conexion = new ConexionBase();
               con2 = Conexion.getConnection();
               Statement st = con2.createStatement();
               String SQLModifica = "UPDATE PERSONA SET nombre=?, apellido=?, cedula=?, edad=? WHERE id=?";
               PreparedStatement pst = con2.prepareStatement(SQLModifica);
               pst.setInt(5, Integer.parseInt(txtId.getText()));
               pst.setString(1, txtNombre.getText());
               pst.setString(2, txtApellido.getText());
               pst.setInt(3, Integer.parseInt(txtCedula.getText()));
               pst.setInt(4, Integer.parseInt(txtEdad.getText()));
               int s = pst.executeUpdate();
               pst.close();
               
               if(s > 0){
                   JOptionPane.showMessageDialog(null,"Datos modificar correctamente");
               }
                
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,"Error al modificar");
            }
        }
    }//GEN-LAST:event_btnModificar4ActionPerformed

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        FrmBuscarRegistros buscar = new FrmBuscarRegistros();
        buscar.setVisible(true);
        setLocationRelativeTo(null);
        this.setVisible(false);

    }//GEN-LAST:event_txtBuscarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int fila = this.tblPersona.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Para eliminar un registro primero debe seleccionarlo");
        } else {
            int Elimninar = JOptionPane.showConfirmDialog(null, "¿Desea elimar este registro?",
                    "Pregunta", JOptionPane.ERROR_MESSAGE, JOptionPane.YES_NO_OPTION);
            if (Elimninar == JOptionPane.YES_NO_OPTION) {
                try {
                    Connection con3 = null;
                    ConexionBase Conexion = new ConexionBase();
                    con3 = Conexion.getConnection();
                    Statement st = con3.createStatement();
                    String SQLElimina = "DELETE * FROM PERSONA WHERE id=?";
                    PreparedStatement pst = con3.prepareStatement(SQLElimina);

                    pst.setInt(1, Integer.parseInt(txtId.getText()));
                    int n = pst.executeUpdate();
                    if (n > 0) {
                        JOptionPane.showMessageDialog(null, "Elemento eliminado correctamente");
                    }
                    MostrarDatos();
                    mostrarDatosTabla();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error al eliminar los datos" + e);
                }
            }

        }
    }//GEN-LAST:event_jButton1ActionPerformed

    public void MostrarDatos() {
        DefaultTableModel miTabla = (DefaultTableModel) tblPersona.getModel();
        String EncabezadoTabla[] = {"ID PERSONA", "NOMBRE", "APELLIDO", "CEDULA", "EDAD"};
        miTabla = new DefaultTableModel(null, EncabezadoTabla);
        tblPersona.setModel(miTabla);
    }

    public void mostrarDatosTabla() {
        try {
            Connection Conex = null;
            DefaultTableModel lamismatabla = (DefaultTableModel) tblPersona.getModel();
            ConexionBase conectame = new ConexionBase();
            Conex = conectame.getConnection();
            String Registro[] = new String[5];
            String SQL = "SELECT * FROM Persona";
            Statement sentencia = Conex.createStatement();
            ResultSet rst = sentencia.executeQuery(SQL);

            while (rst.next()) {

                Registro[0] = rst.getString("Id");
                Registro[1] = rst.getString("Nombre");
                Registro[2] = rst.getString("Apellido");
                Registro[3] = rst.getString("Cedula");
                Registro[4] = rst.getString("Edad");
                lamismatabla.addRow(Registro);
            }
            tblPersona.setModel(lamismatabla);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, " Error metodo mostrarDatosTabla!! Los Datos no se pueden mostrar correctamente" + ex);
        }

    }

    public void limpiarTabla() {

        this.txtId.setText("");
        this.txtNombre.setText("");
        this.txtApellido.setText("");
        this.txtEdad.setText("");
        this.txtCedula.setText("");
        this.txtId.requestFocus();
    }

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
            java.util.logging.Logger.getLogger(DatosPersonales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DatosPersonales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DatosPersonales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DatosPersonales.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DatosPersonales().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar4;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblPersona;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JButton txtBuscar;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
