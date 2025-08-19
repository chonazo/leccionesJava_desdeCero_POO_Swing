package login;

import java.sql.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {

    Conexion instanciaConexionMysql = Conexion.getInstance();

    public Login() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Login");
        this.setSize(450, 580);
    }

    private void validarUsuario() {
        String password = String.valueOf(cajapassword.getPassword());
        String usuario = cajaTextoUsuario.getText().trim();

        if (password.equals("") || cajaTextoUsuario.getText().equals("")) {
            mostrarMensajeErrorAlRegistrarUsusario();
        } else {
            try {
                boolean usuarioExistente = false;
                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement seleccion = conexionMusql.prepareStatement("select * from registros where usuario = '" + usuario + "' and contraseña= '" + password + "'");
                ResultSet consulta = seleccion.executeQuery();

                if (consulta.next()) {
                    usuarioExistente = true;
                    
                    if(usuarioExistente == true){
                        limpiarCampos();
                        CRUD_Tablas crudTabla = new CRUD_Tablas();
                        this.setVisible(false);
                        crudTabla.setVisible(true);
                        
                    }

                }else{
                    mostrarMensajeDeUsuarioNoEncontrado();
                }

            } catch (SQLException e) {
                System.out.println(e);
            }
        }

    }

    private void registrarUsuario() {
        String password = String.valueOf(cajapassword.getPassword());

        if (password.equals("") || cajaTextoUsuario.getText().equals("")) {
            mostrarMensajeErrorAlRegistrarUsusario();
        } else {
            try {
                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement insercion = conexionMusql.prepareStatement("insert into registros(usuario,contraseña) values(?,?)");
                insercion.setString(1, cajaTextoUsuario.getText());
                insercion.setString(2, password);
                insercion.executeUpdate();
                mostrarMensajeDeUsuarioRegistrado();
                limpiarCampos();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }

    }

    private void mostrarMensajeErrorAlRegistrarUsusario() {
        Icon icono = new ImageIcon(getClass().getResource("errorsesion.png"));
        JOptionPane.showMessageDialog(rootPane, "No ha ingresado datos o ha ocurrido un error", "ERROR", JOptionPane.PLAIN_MESSAGE, icono);
    }

    private void mostrarMensajeDeUsuarioRegistrado() {
        Icon icono = new ImageIcon(getClass().getResource("registro.png"));
        JOptionPane.showMessageDialog(rootPane, "Usuario registrado con exito", "Mensaje", JOptionPane.PLAIN_MESSAGE, icono);
    }
    
    private void mostrarMensajeDeUsuarioNoEncontrado() {
        Icon icono = new ImageIcon(getClass().getResource("errorsesion.png"));
        JOptionPane.showMessageDialog(rootPane, "Usuario no encontrado o clave incorrecta", "ERROR", JOptionPane.PLAIN_MESSAGE, icono);
    }

    private void limpiarCampos() {
        cajapassword.setText("");
        cajaTextoUsuario.setText("");

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cajaTextoUsuario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cajapassword = new javax.swing.JPasswordField();
        botonRegistrarUsuario = new javax.swing.JButton();
        botonIniciarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel.setBackground(new java.awt.Color(255, 204, 0));
        panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 36)); // NOI18N
        jLabel1.setText("Iniciar sesion");
        panel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 250, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/PersonaLogin.png"))); // NOI18N
        panel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, -1, 190));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Password: ");
        panel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 350, 90, -1));
        panel.add(cajaTextoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 290, 150, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Usuario: ");
        panel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 290, -1, -1));
        panel.add(cajapassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 350, 150, -1));

        botonRegistrarUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/IconoRegistro.png"))); // NOI18N
        botonRegistrarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegistrarUsuarioActionPerformed(evt);
            }
        });
        panel.add(botonRegistrarUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 420, 110, 80));

        botonIniciarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/IconoIniciarSesion.png"))); // NOI18N
        botonIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonIniciarSesionActionPerformed(evt);
            }
        });
        panel.add(botonIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 420, 110, 80));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, 527, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonRegistrarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegistrarUsuarioActionPerformed
        registrarUsuario();
    }//GEN-LAST:event_botonRegistrarUsuarioActionPerformed

    private void botonIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonIniciarSesionActionPerformed
        validarUsuario();
    }//GEN-LAST:event_botonIniciarSesionActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonIniciarSesion;
    private javax.swing.JButton botonRegistrarUsuario;
    private javax.swing.JTextField cajaTextoUsuario;
    private javax.swing.JPasswordField cajapassword;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel panel;
    // End of variables declaration//GEN-END:variables
}
