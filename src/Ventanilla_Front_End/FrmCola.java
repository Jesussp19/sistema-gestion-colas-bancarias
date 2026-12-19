package Ventanilla_Front_End;

import Beans.Cliente;
import Beans.Cuenta;
import DAO.ArchivoDAO;
import Logic.BancoLogic;
import Logic.CuentaLogic;
import Red.ClienteSocket;
import Red.ConexionGlobal;
import Red.Mensaje;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class FrmCola extends javax.swing.JDialog {

    public int c;
    private List<Cliente> clientesOrdenados = new ArrayList<>();

    public FrmCola(java.awt.Frame parent, boolean modal) throws ClassNotFoundException {
        super(parent, modal);

        ConexionGlobal.conectar("VENTANILLA", "Localhost");

        initComponents();
        setLocationRelativeTo(null);
        cargarColaDesdeServidor();
    }

    void limpiar() {
        lblDni.setText("");
        lblNombre.setText("");
        lblSexo.setText("");
        lblEdad.setText("");
    }

    //esto sirve para ir actualizando
    private void cargarColaDesdeServidor() throws ClassNotFoundException {
        try {
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje mensaje = new Mensaje("OBTENER_COLA", null);
            socket.enviarMensaje(mensaje);

            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();
            if ("RESPUESTA_COLA".equals(respuesta.getTipo())) {
                List<Cliente> lista = (List<Cliente>) respuesta.getContenido();

                // se actualiza la cola
                BancoLogic.listar().clear(); 
                BancoLogic.listar().addAll(lista); 

                mostrarEnLista(lista);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al obtener la cola");
        }
    }

    private void mostrarEnLista(List<Cliente> lista) {
        DefaultListModel model = new DefaultListModel();
        clientesOrdenados.clear(); 

        // Ordenar clientes por tipo de ticket
        for (Cliente c : lista) {
            if (c.getTicket() != null && c.getTicket().getTipo().equals("VIP")) {
                clientesOrdenados.add(c);
            }
        }
        for (Cliente c : lista) {
            if (c.getTicket() != null && c.getTicket().getTipo().equals("MEDIO")) {
                clientesOrdenados.add(c);
            }
        }
        for (Cliente c : lista) {
            if (c.getTicket() != null && c.getTicket().getTipo().equals("COMUN")) {
                clientesOrdenados.add(c);
            }
        }

        for (Cliente c : clientesOrdenados) {
            model.addElement(c.getTicket().getNumero());
        }

        lstCola.setModel(model);
    }

    private String getDniSeleccionado() {
        int idx = lstCola.getSelectedIndex();
        if (idx == -1) {
            return null;
        }
        return lstCola.getModel().getElementAt(idx);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblDni = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblSexo = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstCola = new javax.swing.JList<>();
        btnMenu = new javax.swing.JButton();
        btnMovimientos = new javax.swing.JButton();
        btnAtender = new javax.swing.JButton();
        bntCrearCuenta = new javax.swing.JButton();
        btnReporte = new javax.swing.JButton();
        btnLlamar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(158, 203, 210));

        jPanel1.setBackground(new java.awt.Color(158, 203, 210));

        jLabel1.setText("Aqui va la COla");

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("DNI:");

        lblDni.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblDni, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblDni, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setText("NOMBRE:");

        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setText("SEXO:");

        lblSexo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSexo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setText("EDAD:");

        lblEdad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(lblEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblEdad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        lstCola.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lstColaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(lstCola);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        btnMenu.setText("MENU");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        btnMovimientos.setText("MOVIMIENTOS");
        btnMovimientos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMovimientosActionPerformed(evt);
            }
        });

        btnAtender.setText("ATENDER");
        btnAtender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtenderActionPerformed(evt);
            }
        });

        bntCrearCuenta.setText("CREAR CUENTA");
        bntCrearCuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntCrearCuentaActionPerformed(evt);
            }
        });

        btnReporte.setText("REPORTE");
        btnReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteActionPerformed(evt);
            }
        });

        btnLlamar.setText("LLAMAR");
        btnLlamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLlamarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(183, 183, 183)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnMenu)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnAtender)
                                .addGap(26, 26, 26)
                                .addComponent(bntCrearCuenta)
                                .addGap(17, 17, 17)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnLlamar)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnMovimientos)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnReporte)))))))
                .addContainerGap(51, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMenu)
                    .addComponent(btnAtender)
                    .addComponent(bntCrearCuenta)
                    .addComponent(btnMovimientos)
                    .addComponent(btnReporte))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLlamar)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lstColaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstColaMouseClicked
        // TODO add your handling code here:
        try {
            c = lstCola.getSelectedIndex();
            lblDni.setText(clientesOrdenados.get(c).getDni());
            lblNombre.setText(clientesOrdenados.get(c).getNombre());
            lblSexo.setText(clientesOrdenados.get(c).getSexo() + "");
            lblEdad.setText(clientesOrdenados.get(c).getEdad() + "");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No hay clientes en cola");
        }
    }//GEN-LAST:event_lstColaMouseClicked

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        // TODO add your handling code here:
        FrmPrincipal_Ventanilla prin = new FrmPrincipal_Ventanilla();
        prin.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnAtenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtenderActionPerformed
        // TODO add your handling code here:
        try {
            int c = lstCola.getSelectedIndex();
            if (c == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un cliente de la cola.");
                return;
            }

            // ✅ Obtener DNI directamente del cliente ordenado (no del ticket)
            String dni = clientesOrdenados.get(c).getDni();

            // Enviar solicitud de atención al servidor
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje mensaje = new Mensaje("ATENDER_CLIENTE", dni);
            socket.enviarMensaje(mensaje);
            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();

            if ("CLIENTE_ATENDIDO".equals(respuesta.getTipo())) {
                JOptionPane.showMessageDialog(this, "Cliente atendido correctamente.");
                limpiar();
                BancoLogic.listar().removeIf(cli -> cli.getDni().equalsIgnoreCase(dni));
                cargarColaDesdeServidor();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo atender al cliente.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al atender cliente:\n" + ex.getMessage());
        }
    }//GEN-LAST:event_btnAtenderActionPerformed

    private void btnMovimientosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMovimientosActionPerformed
        String dniSel = lblDni.getText().trim(); // ✅ Usamos el DNI que ya está mostrado
        if (dniSel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente en cola");
            return;
        }
        try {
            // Verificar si el cliente tiene cuentas
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje msg = new Mensaje("OBTENER_CLIENTE_POR_DNI", dniSel);
            socket.enviarMensaje(msg);
            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();
            if ("CLIENTE_ENCONTRADO".equals(respuesta.getTipo())) {
                Cliente cliente = (Cliente) respuesta.getContenido();
                if (cliente.getCuentas() == null || cliente.getCuentas().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El cliente no tiene cuentas.\nDebe crear una cuenta primero.");
                    return;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
                return;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al verificar cuentas: " + ex.getMessage());
            return;
        }
        FrmMovimientos frm = new FrmMovimientos(null, true, dniSel);
        frm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMovimientosActionPerformed

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
        // TODO add your handling code here:
        try {
            if (BancoLogic.TotalClientes() == 0) {
                JOptionPane.showMessageDialog(this, "No hay clientes en cola");
            } else {
                FrmReporte rep = new FrmReporte(null, true);
                rep.setVisible(true);
                dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }//GEN-LAST:event_btnReporteActionPerformed

    private void bntCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntCrearCuentaActionPerformed
        // TODO add your handling code here:
        try {
            if (BancoLogic.TotalClientes() == 0) {
                JOptionPane.showMessageDialog(this, "No hay clientes en cola");
            } else if (!lstCola.isSelectedIndex(c)) {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente en cola");
            } else {
                int ob = JOptionPane.showConfirmDialog(null, "¿El cliente esta seguro que desea crear una cuenta?", "Crear Cuenta", JOptionPane.YES_NO_OPTION);
                if (ob == JOptionPane.YES_OPTION) {
                    c = lstCola.getSelectedIndex();
                    String dniCliente = lblDni.getText();

                    // Crear cuenta
                    Cuenta cuenta = CuentaLogic.crearCuenta();
                    BancoLogic.agregarCuentaCliente(dniCliente, cuenta);

                    // Enviar al servidor
                    ClienteSocket socket = ConexionGlobal.getCliente();
                    Object[] datos = {dniCliente, cuenta};
                    Mensaje mensaje = new Mensaje("CREAR_CUENTA", datos);
                    socket.enviarMensaje(mensaje);

                    Mensaje respuesta = (Mensaje) socket.recibirRespuesta();
                    if ("CUENTA_CREADA".equals(respuesta.getTipo())) {
                        // ACTUALIZAR LISTAS LOCALES DESPUÉS DE CREAR CUENTA
                        BancoLogic.listarClieCuen().clear();
                        BancoLogic.listarClieCuen().addAll(ArchivoDAO.cargarClientesConCuenta());
                        // ACTUALIZAR EL CLIENTE ACTUAL SI ESTÁ EN LA COLA
                        for (Cliente c : BancoLogic.listar()) {
                            if (c.getDni().equals(dniCliente)) {
                                c.getCuentas().add(cuenta);  // Añadir la nueva cuenta localmente
                                break;
                            }
                        }

                        cargarColaDesdeServidor();

                        JOptionPane.showMessageDialog(this, "Cuenta creada exitosamente!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Error al crear cuenta: " + respuesta.getContenido());
                    }
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_bntCrearCuentaActionPerformed

    private void btnLlamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLlamarActionPerformed
        try {
            int index = lstCola.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente en la cola.");
                return;
            }

            // Obtener el ticket del cliente seleccionado
            String ticket = lstCola.getModel().getElementAt(index).toString();

            // Establece aquí la ventanilla correspondiente (puede ser fija o configurable)
            String ventanilla = "1"; // o "2" si estás en otra ventanilla

            // Enviar al servidor
            ClienteSocket socket = ConexionGlobal.getCliente();
            String[] datos = new String[]{ventanilla, ticket};
            Mensaje mensaje = new Mensaje("LLAMAR_CLIENTE", datos);
            socket.enviarMensaje(mensaje);

            // Confirmación opcional
            System.out.println("Llamando desde ventanilla " + ventanilla + " al ticket " + ticket);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al llamar al cliente: " + e.getMessage());
        }
    }//GEN-LAST:event_btnLlamarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FrmCola dialog = null;
                try {
                    dialog = new FrmCola(new javax.swing.JFrame(), true);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(FrmCola.class.getName()).log(Level.SEVERE, null, ex);
                }
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntCrearCuenta;
    private javax.swing.JButton btnAtender;
    private javax.swing.JButton btnLlamar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnMovimientos;
    private javax.swing.JButton btnReporte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JList<String> lstCola;
    // End of variables declaration//GEN-END:variables
}
