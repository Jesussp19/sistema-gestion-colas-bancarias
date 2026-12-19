package Ventanilla_Front_End;

import Beans.Cliente;
import Beans.Cuenta;
import Beans.Movimiento;
import Logic.BancoLogic;
import Red.ClienteSocket;
import Red.ConexionGlobal;
import Red.Mensaje;
import com.formdev.flatlaf.FlatLightLaf;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class FrmMovimientos_Ventanilla extends javax.swing.JDialog {

    Cliente clienteActual;
    Cuenta cuentaEscogida;
    private String dniCliente;

    public FrmMovimientos_Ventanilla(java.awt.Frame parent, boolean modal, String dniCliente) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(this);
        this.dniCliente = dniCliente;
        mostrar();
        redondear();
    }
    
    public void redondear(){
        btnRetirar.putClientProperty("FlatLaf.style", "arc: 60");
        btnAtender.putClientProperty("FlatLaf.style", "arc: 60");
        btnDepositar.putClientProperty("FlatLaf.style", "arc: 60");
        panelDNI.putClientProperty("FlatLaf.style", "arc: 30");
        panelEdad.putClientProperty("FlatLaf.style", "arc: 30");
        panelMonto.putClientProperty("FlatLaf.style", "arc: 30");
        panelNombre.putClientProperty("FlatLaf.style", "arc: 30");
        panelNroCue.putClientProperty("FlatLaf.style", "arc: 30");
        panelSexo.putClientProperty("FlatLaf.style", "arc: 30");
        panelSaldo.putClientProperty("FlatLaf.style", "arc: 30");
        cmbCuentas.putClientProperty("FlatLaf.style", "arc: 30");
        panelDatos.putClientProperty("FlatLaf.style", "arc: 30");
        panelMovimientos.putClientProperty("FlatLaf.style", "arc: 30");
    }

    private FrmMovimientos_Ventanilla(JFrame jFrame) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void mostrar() {
        try {
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje msg = new Mensaje("OBTENER_CLIENTE_POR_DNI", dniCliente);
            socket.enviarMensaje(msg);
            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();

            if ("CLIENTE_ENCONTRADO".equals(respuesta.getTipo())) {
                clienteActual = (Cliente) respuesta.getContenido();

                lblDni.setText(clienteActual.getDni());
                lblNombre.setText(clienteActual.getNombre());
                lblSexo.setText(String.valueOf(clienteActual.getSexo()));
                lblEdad.setText(String.valueOf(clienteActual.getEdad()));

                if (clienteActual.getCuentas() != null && !clienteActual.getCuentas().isEmpty()) {
                    DefaultComboBoxModel model = new DefaultComboBoxModel();
                    for (Cuenta cuenta : clienteActual.getCuentas()) {
                        model.addElement(cuenta.getNroCuenta());
                    }
                    cmbCuentas.setModel(model);

                    cuentaEscogida = clienteActual.getCuentas().get(0);
                    lblNroCuenta.setText(cuentaEscogida.getNroCuenta());
                    lblSaldo.setText(String.valueOf(cuentaEscogida.getSaldo()));
                    mostrarMov();
                } else {
                    JOptionPane.showMessageDialog(this, "Este cliente aún no tiene cuentas registradas.");
                    lblNroCuenta.setText("-");
                    lblSaldo.setText("0.0");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado en el servidor");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar cliente: " + ex.getMessage());
        }
    }

    public void mostrarMov() {
        if (cuentaEscogida != null) {
            DefaultTableModel model = (DefaultTableModel) tblMovimiento.getModel();
            model.setRowCount(0);

            for (Movimiento mov : cuentaEscogida.getMovimientos()) {
                model.addRow(new Object[]{
                    mov.fechaReal(),
                    mov.getTipo(),
                    mov.getMonto()
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "No hay cuenta seleccionada para mostrar movimientos.");
        }
    }

    public void refrescarComboCuentas() {
        model = BancoLogic.Cuentas(clienteActual);
        cmbCuentas.setModel(model);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        panelDatos = new javax.swing.JPanel();
        panelDNI = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblDni = new javax.swing.JLabel();
        panelNombre = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        panelSexo = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblSexo = new javax.swing.JLabel();
        panelEdad = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        panelNroCue = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        lblNroCuenta = new javax.swing.JLabel();
        cmbCuentas = new javax.swing.JComboBox<>();
        btnAtender = new javax.swing.JButton();
        panelMovimientos = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMovimiento = new javax.swing.JTable();
        panelMonto = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        btnDepositar = new javax.swing.JButton();
        btnRetirar = new javax.swing.JButton();
        panelSaldo = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        panelDatos.setBackground(new java.awt.Color(182, 225, 246));
        panelDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos"));
        panelDatos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelDNI.setBackground(new java.awt.Color(255, 255, 255));
        panelDNI.setForeground(new java.awt.Color(255, 255, 255));
        panelDNI.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel1.setText("DNI:");
        panelDNI.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, -1, -1, 40));

        lblDni.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblDni.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelDNI.add(lblDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 190, 40));

        panelDatos.add(panelDNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, 450, 40));

        panelNombre.setBackground(new java.awt.Color(255, 255, 255));
        panelNombre.setForeground(new java.awt.Color(255, 255, 255));
        panelNombre.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel3.setText("Nombre:");
        panelNombre.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, -1, 40));

        lblNombre.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelNombre.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 190, 40));

        panelDatos.add(panelNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 450, 40));

        panelSexo.setBackground(new java.awt.Color(255, 255, 255));
        panelSexo.setForeground(new java.awt.Color(255, 255, 255));
        panelSexo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel7.setText("Sexo:");
        panelSexo.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, -1, 40));

        lblSexo.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblSexo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelSexo.add(lblSexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 190, 40));

        panelDatos.add(panelSexo, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, 450, 40));

        panelEdad.setBackground(new java.awt.Color(255, 255, 255));
        panelEdad.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel11.setText("Edad:");
        panelEdad.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, -1, 40));

        lblEdad.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblEdad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelEdad.add(lblEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 190, 41));

        panelDatos.add(panelEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 450, 40));

        panelNroCue.setBackground(new java.awt.Color(255, 255, 255));
        panelNroCue.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 24)); // NOI18N
        jLabel13.setText("N° de Cuenta:");
        panelNroCue.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, -1, 40));

        lblNroCuenta.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblNroCuenta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelNroCue.add(lblNroCuenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 0, 190, 40));

        panelDatos.add(panelNroCue, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 300, 450, 40));

        cmbCuentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCuentasActionPerformed(evt);
            }
        });
        panelDatos.add(cmbCuentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 410, 212, 39));

        btnAtender.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnAtender.setText("ATENDER");
        btnAtender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtenderActionPerformed(evt);
            }
        });
        panelDatos.add(btnAtender, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 510, 133, 56));

        panelMovimientos.setBackground(new java.awt.Color(193, 221, 249));
        panelMovimientos.setBorder(javax.swing.BorderFactory.createTitledBorder("Movimientos"));

        tblMovimiento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Tipo", "Monto"
            }
        ));
        jScrollPane1.setViewportView(tblMovimiento);

        panelMonto.setBackground(new java.awt.Color(255, 255, 255));

        jLabel19.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); // NOI18N
        jLabel19.setText("Monto:");

        txtMonto.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        txtMonto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtMonto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMontoKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout panelMontoLayout = new javax.swing.GroupLayout(panelMonto);
        panelMonto.setLayout(panelMontoLayout);
        panelMontoLayout.setHorizontalGroup(
            panelMontoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMontoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelMontoLayout.setVerticalGroup(
            panelMontoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMontoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMontoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtMonto, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        btnDepositar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnDepositar.setText("DEPOSITAR");
        btnDepositar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepositarActionPerformed(evt);
            }
        });

        btnRetirar.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        btnRetirar.setText("RETIRAR");
        btnRetirar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetirarActionPerformed(evt);
            }
        });

        panelSaldo.setBackground(new java.awt.Color(255, 255, 255));

        jLabel20.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); // NOI18N
        jLabel20.setText("Saldo:");

        lblSaldo.setFont(new java.awt.Font("Microsoft JhengHei UI Light", 0, 24)); // NOI18N
        lblSaldo.setText("S/.");

        javax.swing.GroupLayout panelSaldoLayout = new javax.swing.GroupLayout(panelSaldo);
        panelSaldo.setLayout(panelSaldoLayout);
        panelSaldoLayout.setHorizontalGroup(
            panelSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSaldoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 83, Short.MAX_VALUE)
                .addComponent(lblSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        panelSaldoLayout.setVerticalGroup(
            panelSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSaldoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panelMovimientosLayout = new javax.swing.GroupLayout(panelMovimientos);
        panelMovimientos.setLayout(panelMovimientosLayout);
        panelMovimientosLayout.setHorizontalGroup(
            panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMovimientosLayout.createSequentialGroup()
                .addContainerGap(68, Short.MAX_VALUE)
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelMonto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelMovimientosLayout.createSequentialGroup()
                        .addComponent(btnDepositar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRetirar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(panelSaldo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(53, 53, 53))
        );
        panelMovimientosLayout.setVerticalGroup(
            panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovimientosLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(panelMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDepositar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRetirar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(panelSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 577, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelDatos, javax.swing.GroupLayout.DEFAULT_SIZE, 612, Short.MAX_VALUE)
                    .addComponent(panelMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbCuentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCuentasActionPerformed
        String nro = (String) cmbCuentas.getSelectedItem();
        for (Cuenta cuenta : clienteActual.getCuentas()) {
            if (cuenta.getNroCuenta().equals(nro)) {
                cuentaEscogida = cuenta;
                break;
            }
        }
        lblNroCuenta.setText(cuentaEscogida.getNroCuenta());
        lblSaldo.setText(String.valueOf(cuentaEscogida.getSaldo()));
        mostrarMov();
    }//GEN-LAST:event_cmbCuentasActionPerformed

    private void btnAtenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtenderActionPerformed
        // TODO add your handling code here:
        try {
            String dni = lblDni.getText();
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje mensaje = new Mensaje("ATENDER_CLIENTE", dni);
            socket.enviarMensaje(mensaje);
            Mensaje resultado = (Mensaje) socket.recibirRespuesta();
            if ("CLIENTE_ATENDIDO".equals(resultado.getTipo())) {
                JOptionPane.showMessageDialog(this, "Cliente atendido correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo atender al cliente.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al atender: " + ex.getMessage());
        }
        this.dispose();
        new FrmPrincipal_Ventanilla().setVisible(true);
    }//GEN-LAST:event_btnAtenderActionPerformed

    private void btnDepositarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepositarActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMonto.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad a depositar");
                return;
            }
            double monto = Double.parseDouble(txtMonto.getText());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad mayor a cero");
                return;
            }

            Object[] datos = {lblDni.getText(), cuentaEscogida.getNroCuenta(), monto};
            Mensaje msg = new Mensaje("DEPOSITAR", datos);
            ClienteSocket socket = ConexionGlobal.getCliente();
            socket.enviarMensaje(msg);
            boolean exito = (boolean) socket.recibirRespuesta();

            if (exito) {
                double nuevoSaldo = cuentaEscogida.getSaldo() + monto;
                cuentaEscogida.setSaldo(nuevoSaldo);
                Movimiento mov = new Movimiento(monto);
                mov.setTipo("DEPOSITO");
                cuentaEscogida.getMovimientos().add(mov);

                mostrarMov();
                lblSaldo.setText(String.valueOf(nuevoSaldo));
                txtMonto.setText("");
                JOptionPane.showMessageDialog(this, "Deposito realizado correctamente");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo realizar el deposito");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto valido");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en el deposito: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnDepositarActionPerformed

    private void btnRetirarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirarActionPerformed
        // TODO add your handling code here:
        try {
            if (txtMonto.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad a retirar");
                return;
            }
            double monto = Double.parseDouble(txtMonto.getText());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad mayor a cero");
                return;
            }

            Object[] datos = {lblDni.getText(), cuentaEscogida.getNroCuenta(), monto};
            Mensaje msg = new Mensaje("RETIRAR", datos);
            ClienteSocket socket = ConexionGlobal.getCliente();
            socket.enviarMensaje(msg);
            boolean exito = (boolean) socket.recibirRespuesta();

            if (exito) {
                double nuevoSaldo = cuentaEscogida.getSaldo() - monto;
                cuentaEscogida.setSaldo(nuevoSaldo);
                Movimiento mov = new Movimiento(monto);
                mov.setTipo("RETIRO");
                cuentaEscogida.getMovimientos().add(mov);

                mostrarMov();
                lblSaldo.setText(String.valueOf(nuevoSaldo));
                txtMonto.setText("");
                JOptionPane.showMessageDialog(this, "Retiro realizado correctamente");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo realizar el retiro");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto valido");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en el retiro: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnRetirarActionPerformed

    private void txtMontoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMontoKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();

        if (!Character.isDigit(c) && c != '.') {
            evt.consume();
        }
    }//GEN-LAST:event_txtMontoKeyTyped

    
    public static void main(String args[]) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FrmMovimientos_Ventanilla dialog = new FrmMovimientos_Ventanilla(new javax.swing.JFrame());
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
    private javax.swing.JButton btnAtender;
    private javax.swing.JButton btnDepositar;
    private javax.swing.JButton btnRetirar;
    private javax.swing.JComboBox<String> cmbCuentas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNroCuenta;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JPanel panelDNI;
    private javax.swing.JPanel panelDatos;
    private javax.swing.JPanel panelEdad;
    private javax.swing.JPanel panelMonto;
    private javax.swing.JPanel panelMovimientos;
    private javax.swing.JPanel panelNombre;
    private javax.swing.JPanel panelNroCue;
    private javax.swing.JPanel panelSaldo;
    private javax.swing.JPanel panelSexo;
    private javax.swing.JTable tblMovimiento;
    private javax.swing.JTextField txtMonto;
    // End of variables declaration//GEN-END:variables
    DefaultTableModel mov;
    DefaultComboBoxModel model;
    private int c;
}
