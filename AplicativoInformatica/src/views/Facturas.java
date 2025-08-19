package views;

import Conexion.Conexion;
import java.awt.Color;
import java.awt.Font;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

public class Facturas extends javax.swing.JPanel {

    Conexion instanciaConexionMysql = Conexion.getInstance();
    DefaultTableModel modelo;
    Object[] registro = new Object[]{};

    public Facturas() {
        initComponents();
        IntStyles();
        tablaip.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaip.getTableHeader().setOpaque(false);
        tablaip.getTableHeader().setBackground(new Color(32, 136, 203));
        tablaip.getTableHeader().setForeground(new Color(255, 255, 255));
        tablaip.setRowHeight(25);
        listarTabla();
    }

    //metodo para pasar registros de una tabla a JDateChooser convierte de datos a date 
    public java.util.Date stringToDate(String dateInString) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        java.util.Date date = null;
        try {
            date = formatter.parse(dateInString);
        } catch (ParseException ex) {
            System.out.println(ex.getLocalizedMessage());
        }
        return date;
    }

    public void IntStyles() {

        lblTitulo.putClientProperty("FlatLaf.style", "font: bold $h1.regular.font");
        lblTitulo.setForeground(Color.blue);

        lblNofactura.putClientProperty("FlatLaf.styleClass", "large");
        lblNofactura.setForeground(Color.black);

        lblidproveedor.putClientProperty("FlatLaf.styleClass", "large");
        lblidproveedor.setForeground(Color.black);

        lblNofactura.putClientProperty("FlatLaf.styleClass", "large");
        lblNofactura.setForeground(Color.black);

        lblmonto.putClientProperty("FlatLaf.styleClass", "large");
        lblmonto.setForeground(Color.black);

        lblffactura.putClientProperty("FlatLaf.styleClass", "large");
        lblffactura.setForeground(Color.black);

        lblfactual.putClientProperty("FlatLaf.styleClass", "large");
        lblfactual.setForeground(Color.black);

        lblsucursal.putClientProperty("FlatLaf.styleClass", "large");
        lblsucursal.setForeground(Color.black);

        lblbuscar.putClientProperty("FlatLaf.styleClass", "large");
        lblbuscar.setForeground(Color.black);

        lblENoFactura.putClientProperty("FlatLaf.styleClass", "large");
        lblENoFactura.setForeground(Color.black);

    }

    public void buscarPorFactura() {

        try {
            modelo = new DefaultTableModel();
            tablaip.setModel(modelo);
            modelo.addColumn("Sucursal");
            modelo.addColumn("Proveedor");
            modelo.addColumn("No Factura");
            modelo.addColumn("Monto");
            modelo.addColumn("F.Factura");
            modelo.addColumn("F.Entregado");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            if (txtbuscar.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "La casilla de buscar no puede quedar vacia");
            } else {
                Statement leer = conexionMusql.createStatement();
                ResultSet rs = leer.executeQuery("select nombre_sucursal,proveedor.razon_social,numero_factura,monto,fecha_factura,fecha_actual from venta join proveedor on venta.id_proveedor = proveedor.id_proveedor where numero_factura like '%" + txtbuscar.getText() + "%'");
                int fila = 0;
                while (rs.next()) {
                    modelo.addRow(registro);
                    modelo.setValueAt(rs.getString("nombre_sucursal"), fila, 0);
                    modelo.setValueAt(rs.getString("razon_social"), fila, 1);
                    modelo.setValueAt(rs.getString("numero_factura"), fila, 2);
                    modelo.setValueAt(rs.getString("monto"), fila, 3);
                    modelo.setValueAt(rs.getString("fecha_factura"), fila, 4);
                    modelo.setValueAt(rs.getString("fecha_actual"), fila, 5);
                    fila++;

                }

            }
            limpiarbuscar();
        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    public void buscarPorProveedor() {

        try {
            modelo = new DefaultTableModel();
            tablaip.setModel(modelo);
            modelo.addColumn("Sucursal");
            modelo.addColumn("Proveedor");
            modelo.addColumn("No Factura");
            modelo.addColumn("Monto");
            modelo.addColumn("F.Factura");
            modelo.addColumn("F.Entregado");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            if (txtbuscar.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "La casilla de buscar no puede quedar vacia");
            } else {
                Statement leer = conexionMusql.createStatement();
                ResultSet rs = leer.executeQuery("select nombre_sucursal,proveedor.razon_social,numero_factura,monto,fecha_factura,fecha_actual from venta join proveedor on venta.id_proveedor = proveedor.id_proveedor where razon_social like '%" + txtbuscar.getText() + "%'");
                int fila = 0;
                while (rs.next()) {
                    modelo.addRow(registro);
                    modelo.setValueAt(rs.getString("nombre_sucursal"), fila, 0);
                    modelo.setValueAt(rs.getString("razon_social"), fila, 1);
                    modelo.setValueAt(rs.getString("numero_factura"), fila, 2);
                    modelo.setValueAt(rs.getString("monto"), fila, 3);
                    modelo.setValueAt(rs.getString("fecha_factura"), fila, 4);
                    modelo.setValueAt(rs.getString("fecha_actual"), fila, 5);
                    fila++;

                }

            }
            limpiarbuscar();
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
        tablaip = new javax.swing.JTable();
        lblsucursal = new javax.swing.JLabel();
        txtsucursal = new javax.swing.JTextField();
        lblidproveedor = new javax.swing.JLabel();
        txtidproveedor = new javax.swing.JTextField();
        lblNofactura = new javax.swing.JLabel();
        txtNofactura = new javax.swing.JTextField();
        lblfactual = new javax.swing.JLabel();
        txtmonto = new javax.swing.JTextField();
        lblmonto = new javax.swing.JLabel();
        txtFfactura = new com.toedter.calendar.JDateChooser();
        lblffactura = new javax.swing.JLabel();
        txtFactual = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();
        btnProveedor = new javax.swing.JButton();
        txtbuscar = new javax.swing.JTextField();
        lblbuscar = new javax.swing.JLabel();
        btnFactura = new javax.swing.JButton();
        txtEditar = new javax.swing.JTextField();
        lblENoFactura = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        btnGenerar = new javax.swing.JButton();
        txtreporte = new com.toedter.calendar.JDateChooser();

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setText("Facturas");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 6, 307, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 255));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 255));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, 144, 10));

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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 660, 340));

        lblsucursal.setText("Sucursal");
        jPanel1.add(lblsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 90, 90, 30));
        jPanel1.add(txtsucursal, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 90, 140, 30));

        lblidproveedor.setText("Id Proveedor");
        jPanel1.add(lblidproveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 140, 90, 30));
        jPanel1.add(txtidproveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 140, 50, 30));

        lblNofactura.setText("No Factura");
        jPanel1.add(lblNofactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 190, 90, 30));
        jPanel1.add(txtNofactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 190, 140, 30));

        lblfactual.setText("F. Actual");
        jPanel1.add(lblfactual, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 330, 90, 30));
        jPanel1.add(txtmonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 240, 140, 30));

        lblmonto.setText("Monto");
        jPanel1.add(lblmonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 240, 90, 30));

        txtFfactura.setDateFormatString("yyyy-MM-dd");
        jPanel1.add(txtFfactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 290, 130, -1));

        lblffactura.setText("F. Factura");
        jPanel1.add(lblffactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 280, 90, 30));

        txtFactual.setDateFormatString("yyyy-MM-dd");
        jPanel1.add(txtFactual, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 340, 130, -1));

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
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 390, 150, 40));

        btnProveedor.setBackground(new java.awt.Color(0, 102, 102));
        btnProveedor.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnProveedor.setForeground(new java.awt.Color(255, 255, 255));
        btnProveedor.setText("Por Proveedor");
        btnProveedor.setBorderPainted(false);
        btnProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProveedorActionPerformed(evt);
            }
        });
        jPanel1.add(btnProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 60, 160, 30));
        jPanel1.add(txtbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 60, 150, 30));

        lblbuscar.setText("Buscar");
        jPanel1.add(lblbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 60, 30));

        btnFactura.setBackground(new java.awt.Color(0, 102, 102));
        btnFactura.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnFactura.setForeground(new java.awt.Color(255, 255, 255));
        btnFactura.setText("Por Factura");
        btnFactura.setBorderPainted(false);
        btnFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacturaActionPerformed(evt);
            }
        });
        jPanel1.add(btnFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, 130, 30));
        jPanel1.add(txtEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 460, 160, 40));

        lblENoFactura.setText("Numero de factura");
        jPanel1.add(lblENoFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 130, 40));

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
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 460, 130, 40));

        btnGenerar.setBackground(new java.awt.Color(0, 51, 51));
        btnGenerar.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        btnGenerar.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerar.setText("Generar PDF");
        btnGenerar.setBorder(null);
        btnGenerar.setFocusPainted(false);
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        jPanel1.add(btnGenerar, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 466, 100, 30));

        txtreporte.setDateFormatString("yyyy-MM-dd");
        jPanel1.add(txtreporte, new org.netbeans.lib.awtextra.AbsoluteConstraints(545, 470, 110, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 511, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        buscarPorFactura();
    }//GEN-LAST:event_btnFacturaActionPerformed

    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        buscarPorProveedor();
    }//GEN-LAST:event_btnProveedorActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {

            if (txtsucursal.getText().equals("") || txtidproveedor.getText().equals("") || txtNofactura.equals("") || txtmonto.equals("")) {
                JOptionPane.showMessageDialog(null, "Para registrar no puede dejar casillas vacias");

            } else {
                String fechaFactura = ((JTextField) txtFfactura.getDateEditor().getUiComponent()).getText();
                String fechaActual = ((JTextField) txtFactual.getDateEditor().getUiComponent()).getText();

                Connection conexionMusql = instanciaConexionMysql.conectar();

                PreparedStatement seleccionar = conexionMusql.prepareStatement("SELECT * FROM venta WHERE numero_factura = '" + txtNofactura.getText() + "' and id_proveedor = " + txtidproveedor.getText() + "");

                ResultSet consulta = seleccionar.executeQuery();

                consulta.next();

                if (consulta.getRow() > 0) {
                    JOptionPane.showMessageDialog(null, "LOS DATOS INGRESADOS YA EXISTEN NO SE PUEDEN REGISTRAR...");
                } else {

                    PreparedStatement insertar = conexionMusql.prepareStatement("insert into venta (nombre_sucursal,id_proveedor,numero_factura,monto,fecha_factura,fecha_actual) values(?,?,?,?,?,?)");

                    insertar.setString(1, txtsucursal.getText());
                    insertar.setInt(2, Integer.parseInt(txtidproveedor.getText()));
                    insertar.setString(3, txtNofactura.getText());
                    insertar.setString(4, txtmonto.getText());
                    //insertar.setInt(4, Integer.parseInt(txtmonto.getText()));
                    insertar.setDate(5, Date.valueOf(fechaFactura));
                    insertar.setDate(6, Date.valueOf(fechaActual));

                    int res = insertar.executeUpdate();

                    if (res > 0) {
                        JOptionPane.showMessageDialog(null, "Registro completado correctamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "Error.. No se realizo el registro");
                    }

                    limpiar();
                    instanciaConexionMysql.cerrarConexion();
                }
            }

        } catch (SQLException e) {
            System.out.println("Error btnRegistrar " + e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void tablaipMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaipMouseClicked

        txtsucursal.setText(modelo.getValueAt(tablaip.getSelectedRow(), 1).toString());
        int idpro = Integer.parseInt((String) modelo.getValueAt(tablaip.getSelectedRow(), 2).toString());
        txtidproveedor.setText("" + idpro);
        txtNofactura.setText(modelo.getValueAt(tablaip.getSelectedRow(), 3).toString());
        txtmonto.setText(modelo.getValueAt(tablaip.getSelectedRow(), 4).toString());
        //int monto = Integer.parseInt((String) modelo.getValueAt(tablaip.getSelectedRow(), 4).toString());
        //txtmonto.setText("" + monto);
        txtFfactura.setDate(stringToDate(modelo.getValueAt(tablaip.getSelectedRow(), 5).toString()));
        txtFactual.setDate(stringToDate(modelo.getValueAt(tablaip.getSelectedRow(), 6).toString()));
    }//GEN-LAST:event_tablaipMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if (txtEditar.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "La casilla de editar no pueden quedar vacio");
        } else {
            try {
                String fFactura;
                java.util.Date date1 = new java.util.Date();
                SimpleDateFormat f1 = new SimpleDateFormat("yyyy-MM-dd");
                fFactura = f1.format(txtFfactura.getDate());

                String fActual;
                java.util.Date date2 = new java.util.Date();
                SimpleDateFormat f2 = new SimpleDateFormat("yyyy-MM-dd");
                fActual = f2.format(txtFactual.getDate());

                String editar = txtEditar.getText().trim();

                Connection conexionMusql = instanciaConexionMysql.conectar();
                PreparedStatement modificar = conexionMusql.prepareStatement("UPDATE venta SET nombre_sucursal = ?, id_proveedor = ?,numero_factura = ?, monto = ?, fecha_factura = ?, fecha_actual = ? where numero_factura LIKE'%" + editar + "%'");

                modificar.setString(1, txtsucursal.getText().trim());
                modificar.setInt(2, Integer.parseInt(txtidproveedor.getText().trim()));
                modificar.setString(3, txtNofactura.getText().trim());
                modificar.setString(4, txtmonto.getText().trim());
                //modificar.setInt(4, Integer.parseInt(txtmonto.getText().trim()));
                modificar.setString(5, fFactura);
                modificar.setString(6, fActual);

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

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        try {
            Conexion conexion = new Conexion();
            Connection conectar = conexion.conectar();
            String fechaReporte = ((JTextField) txtreporte.getDateEditor().getUiComponent()).getText();

            Map parametro = new HashMap();
            parametro.put("fechaActual", fechaReporte);

            JasperReport reporte = null;

            //String path = "C:\\Users\\varios.SALEMMA\\Documents\\NetBeansProjects\\AplicativoInformatica\\reportes\\report1.jasper";
            String path = System.getProperty("user.dir") + "\\reportes\\report1.jasper";
            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);

            JasperPrint jprint = JasperFillManager.fillReport(path, parametro, conectar);
            JasperViewer view = new JasperViewer(jprint, false);
            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            view.setVisible(true);

        } catch (JRException ex) {
            System.out.println("error reporte" + ex);
        } catch (Exception ex) {
            System.out.println("error reporte" + ex);
        }
    }//GEN-LAST:event_btnGenerarActionPerformed

    public void listarTabla() {

        try {
            modelo = new DefaultTableModel();
            tablaip.setModel(modelo);
            modelo.addColumn("Id Venta");
            modelo.addColumn("Sucursal");
            modelo.addColumn("Id. Proveedor");
            modelo.addColumn("No Factura");
            modelo.addColumn("Monto");
            modelo.addColumn("F. Factura");
            modelo.addColumn("F.Actual");

            Connection conexionMusql = instanciaConexionMysql.conectar();

            Statement leer = conexionMusql.createStatement();
            ResultSet rs = leer.executeQuery("select * from venta;");
            int fila = 0;
            while (rs.next()) {
                modelo.addRow(registro);
                modelo.setValueAt(rs.getString("id_venta"), fila, 0);
                modelo.setValueAt(rs.getString("nombre_sucursal"), fila, 1);
                modelo.setValueAt(rs.getString("id_proveedor"), fila, 2);
                modelo.setValueAt(rs.getString("numero_factura"), fila, 3);
                modelo.setValueAt(rs.getString("monto"), fila, 4);
                modelo.setValueAt(rs.getString("fecha_factura"), fila, 5);
                modelo.setValueAt(rs.getString("fecha_actual"), fila, 6);
                fila++;

            }

        } catch (Exception e) {
            System.out.println("buscarIpSucursales()" + e);
        }

    }

    public void limpiar() {
        txtsucursal.setText("");
        txtidproveedor.setText("");
        txtNofactura.setText("");
        txtmonto.setText("");

    }

    public void limpiarbuscar() {
        txtbuscar.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JButton btnProveedor;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblENoFactura;
    private javax.swing.JLabel lblNofactura;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblbuscar;
    private javax.swing.JLabel lblfactual;
    private javax.swing.JLabel lblffactura;
    private javax.swing.JLabel lblidproveedor;
    private javax.swing.JLabel lblmonto;
    private javax.swing.JLabel lblsucursal;
    private javax.swing.JTable tablaip;
    private javax.swing.JTextField txtEditar;
    private com.toedter.calendar.JDateChooser txtFactual;
    private com.toedter.calendar.JDateChooser txtFfactura;
    private javax.swing.JTextField txtNofactura;
    private javax.swing.JTextField txtbuscar;
    private javax.swing.JTextField txtidproveedor;
    private javax.swing.JTextField txtmonto;
    private com.toedter.calendar.JDateChooser txtreporte;
    private javax.swing.JTextField txtsucursal;
    // End of variables declaration//GEN-END:variables
}
