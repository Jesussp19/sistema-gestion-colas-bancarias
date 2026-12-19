package Usuario_Front_End;

import Beans.Cliente;
import Beans.Cuenta;
import Logic.BancoLogic;
import Red.ClienteSocket;
import Red.ConexionGlobal;
import Red.Mensaje;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;

public class FrmInsertar extends javax.swing.JFrame {

    public FrmInsertar() {
        initComponents();
        setLocationRelativeTo(null);
        txtDni1.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                verificar();
            }
        });
    }

    private void verificar() {
        String dni = txtDni1.getText().trim();
        if (dni.length() < 8) {
            return;
        }

        try {
            // Verifica si cliente ya tiene cuenta
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje msgCuenta = new Mensaje("OBTENER_CLIENTES_CON_CUENTA", null);
            socket.enviarMensaje(msgCuenta);
            Mensaje rspCuenta = (Mensaje) socket.recibirRespuesta();

            if ("RESPUESTA_CLIENTES_CON_CUENTA".equals(rspCuenta.getTipo())) {
                List<Cliente> clientes = (List<Cliente>) rspCuenta.getContenido();
                boolean existe = clientes.stream().anyMatch(c -> c.getDni().equalsIgnoreCase(dni));

                if (existe) {
                    JOptionPane.showMessageDialog(this,
                            "Este cliente ya tiene cuenta."
                            + "\nPor favor use el campo de busqueda para recuperar sus datos.");
                    Bloquear(false);
                    txtDni1.setText("");
                    return;
                }
            }

            // Verifica si está en la cola
            Mensaje msgCola = new Mensaje("OBTENER_COLA", null);
            socket.enviarMensaje(msgCola);
            Mensaje rspCola = (Mensaje) socket.recibirRespuesta();

            if ("RESPUESTA_COLA".equals(rspCola.getTipo())) {
                List<Cliente> cola = (List<Cliente>) rspCola.getContenido();
                boolean enCola = cola.stream().anyMatch(c -> c.getDni().equalsIgnoreCase(dni));

                if (enCola) {
                    JOptionPane.showMessageDialog(this, "Este cliente ya esta en la cola del servidor.");
                    Bloquear(false);
                    return;
                }
            }

            // si no se encuentra en ninguna lista, lo agrega a la cola
            Bloquear(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al verificar DNI: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGrupo = new javax.swing.ButtonGroup();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        PanelBBVA = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        panelcuenta = new javax.swing.JPanel();
        btnBuscar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        panelregistro = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtDni1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        rbtnFem = new javax.swing.JRadioButton();
        rbtnMasc = new javax.swing.JRadioButton();
        jLabel7 = new javax.swing.JLabel();
        sliEdad = new javax.swing.JSlider();
        txtEdad = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(0, 51, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnRegistrar.setBackground(new java.awt.Color(0, 51, 102));
        btnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        jPanel2.add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 650, 210, 40));

        btnMenu.setBackground(new java.awt.Color(0, 51, 102));
        btnMenu.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMenu.setText("MENU");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });
        jPanel2.add(btnMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 656, 210, 40));

        PanelBBVA.setBackground(new java.awt.Color(255, 255, 255));
        PanelBBVA.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Z_Imagenes/logoBBVAmini.png"))); // NOI18N
        PanelBBVA.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(41, 6, -1, -1));

        jLabel9.setFont(new java.awt.Font("Tw Cen MT", 0, 36)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 51, 102));
        jLabel9.setText("Bienvenido a BBVA, por favor regístrate.");
        PanelBBVA.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 30, 780, 50));

        jPanel2.add(PanelBBVA, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1340, 110));

        panelcuenta.setBackground(new java.awt.Color(255, 255, 255));
        panelcuenta.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Z_Imagenes/vaso (2).png"))); // NOI18N
        btnBuscar.setBorder(null);
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        panelcuenta.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 370, 60, 60));

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 51, 102));
        jLabel2.setText("registrado en la cola.");
        panelcuenta.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 820, 50));

        jLabel10.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 51, 102));
        jLabel10.setText("Si ya tienes una cuenta, ingresa tu DNI para que seas ");
        panelcuenta.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 820, 50));

        txtDni.setFont(new java.awt.Font("Tw Cen MT", 0, 36)); // NOI18N
        txtDni.setForeground(new java.awt.Color(0, 51, 102));
        txtDni.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDniKeyTyped(evt);
            }
        });
        panelcuenta.add(txtDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 380, 284, 40));

        jLabel3.setFont(new java.awt.Font("Tw Cen MT", 0, 36)); // NOI18N
        jLabel3.setText("DNI:");
        panelcuenta.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 380, 78, 44));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Z_Imagenes/persona.png"))); // NOI18N
        panelcuenta.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 150, -1, -1));

        jLabel11.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 51, 102));
        jLabel11.setText("HOLA!");
        panelcuenta.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 120, 60));

        jPanel2.add(panelcuenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 610, 480));

        panelregistro.setBackground(new java.awt.Color(255, 255, 255));
        panelregistro.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 51, 102));
        jLabel8.setText("REGÍSTRATE");
        panelregistro.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 210, 60));

        jLabel4.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel4.setText("DNI:");
        panelregistro.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 90, 50));

        txtDni1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtDni1.setForeground(new java.awt.Color(0, 51, 102));
        txtDni1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtDni1.setToolTipText("");
        txtDni1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDni1ActionPerformed(evt);
            }
        });
        txtDni1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDni1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDni1KeyTyped(evt);
            }
        });
        panelregistro.add(txtDni1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 80, 390, 40));

        jLabel6.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel6.setText("NOMBRE:");
        panelregistro.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, -1, 30));

        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtNombre.setForeground(new java.awt.Color(0, 51, 102));
        txtNombre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNombre.setToolTipText("");
        txtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreKeyTyped(evt);
            }
        });
        panelregistro.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, 390, 40));

        jLabel5.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel5.setText("SEXO:");
        panelregistro.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, -1, -1));

        rbtnFem.setBackground(new java.awt.Color(255, 255, 255));
        btnGrupo.add(rbtnFem);
        rbtnFem.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        rbtnFem.setForeground(new java.awt.Color(0, 51, 102));
        rbtnFem.setText("Femenino");
        panelregistro.add(rbtnFem, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, -1, -1));

        rbtnMasc.setBackground(new java.awt.Color(255, 255, 255));
        btnGrupo.add(rbtnMasc);
        rbtnMasc.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        rbtnMasc.setForeground(new java.awt.Color(0, 51, 102));
        rbtnMasc.setText("Masculino");
        panelregistro.add(rbtnMasc, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 200, -1, -1));

        jLabel7.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel7.setText("EDAD:");
        panelregistro.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 270, -1, -1));

        sliEdad.setBackground(new java.awt.Color(199, 218, 251));
        sliEdad.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                sliEdadStateChanged(evt);
            }
        });
        panelregistro.add(sliEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, 210, -1));

        txtEdad.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtEdad.setForeground(new java.awt.Color(0, 51, 102));
        panelregistro.add(txtEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 70, 40));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Z_Imagenes/pig.png"))); // NOI18N
        panelregistro.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 270, -1, -1));

        jPanel2.add(panelregistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 150, 580, 480));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1368, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 717, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            String dni = txtDni1.getText().trim();

            if (dni.length() < 8) {
                JOptionPane.showMessageDialog(this, "Ingrese correctamente el numero de DNI");
                return;
            }

            // Verifica si tiene cuenta, revisa en el servidor 
            ClienteSocket socket = Red.ConexionGlobal.getCliente();
            Mensaje consulta = new Mensaje("OBTENER_CLIENTES_CON_CUENTA", null);
            socket.enviarMensaje(consulta);
            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();

            boolean tieneCuenta = false;
            Cliente clienteExistente = null;

            if ("RESPUESTA_CLIENTES_CON_CUENTA".equals(respuesta.getTipo())) {
                List<Cliente> clientes = (List<Cliente>) respuesta.getContenido();
                for (Cliente c : clientes) {
                    if (c.getDni().equalsIgnoreCase(dni)) {
                        tieneCuenta = true;
                        clienteExistente = c;
                        break;
                    }
                }
            }

            Cliente cliente;

            if (tieneCuenta) {
                // un cliente con cuentas
                cliente = clienteExistente;
            } else {
                if (txtNombre.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Ingrese su nombre");
                    return;
                }
                if (!rbtnFem.isSelected() && !rbtnMasc.isSelected()) {
                    JOptionPane.showMessageDialog(this, "Seleccione su identidad de genero");
                    return;
                }

                int edad;
                try {
                    edad = Integer.parseInt(txtEdad.getText().trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Ingrese una edad valida");
                    return;
                }

                if (edad < 18) {
                    JOptionPane.showMessageDialog(this, "Debe ser mayor de edad");
                    return;
                }
                char sexo = rbtnFem.isSelected() ? 'F' : 'M';
                String nombre = txtNombre.getText().trim();
                cliente = new Cliente(dni, nombre, sexo, edad);
                cliente.setCuentas(null);
            }

            Mensaje msgCola = new Mensaje("OBTENER_COLA", null);
            socket.enviarMensaje(msgCola);
            Mensaje rspCola = (Mensaje) socket.recibirRespuesta();
            if ("RESPUESTA_COLA".equals(rspCola.getTipo())) {
                List<Cliente> cola = (List<Cliente>) rspCola.getContenido();
                boolean yaEnCola = cola.stream().anyMatch(c -> c.getDni().equalsIgnoreCase(dni));
                if (yaEnCola) {
                    JOptionPane.showMessageDialog(this, "Este cliente ya esta en la cola");
                    return;
                }
            }

            // envia los datos al servidor 
            Mensaje enviar = new Mensaje("INSERTAR_CLIENTE", cliente);
            socket.enviarMensaje(enviar);
            JOptionPane.showMessageDialog(null, BancoLogic.numTicket(cliente));
            JOptionPane.showMessageDialog(this, "Cliente enviado a la cola correctamente");
            limpiar();
            txtDni.setText("");
            Editar(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar cliente: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        // TODO add your handling code here:
        FrmPrincipal_Usuario prin = new FrmPrincipal_Usuario();
        prin.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuActionPerformed

    private void txtDni1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDni1KeyPressed
        // TODO add your handling code here:
        int c = evt.getKeyCode();
        if (KeyEvent.VK_ENTER == c) {
            txtNombre.requestFocus();
        }
    }//GEN-LAST:event_txtDni1KeyPressed

    private void sliEdadStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_sliEdadStateChanged
        int c = sliEdad.getValue();
        txtEdad.setText(c + "");
    }//GEN-LAST:event_sliEdadStateChanged

    private void txtDni1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDni1KeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();

        if (!Character.isDigit(c)) {
            evt.consume();
        }

        if (txtDni1.getText().length() >= 8) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDni1KeyTyped

    private void txtNombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if (Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtNombreKeyTyped

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        try {
            String dni = txtDni.getText().trim();
            if (dni.length() < 8) {
                JOptionPane.showMessageDialog(this, "Ingrese un DNI valido de 8 digitos");
                return;
            }

            // verifica por medio del servidor si el cliente tiene cuenta
            ClienteSocket socket = ConexionGlobal.getCliente();
            Mensaje mensaje = new Mensaje("OBTENER_CLIENTES_CON_CUENTA", null);
            socket.enviarMensaje(mensaje);
            Mensaje respuesta = (Mensaje) socket.recibirRespuesta();

            if ("RESPUESTA_CLIENTES_CON_CUENTA".equals(respuesta.getTipo())) {
                List<Cliente> clientesConCuenta = (List<Cliente>) respuesta.getContenido();
                Optional<Cliente> clienteEncontrado = clientesConCuenta.stream()
                        .filter(c -> c.getDni().equalsIgnoreCase(dni))
                        .findFirst();

                if (clienteEncontrado.isPresent()) {
                    Cliente c = clienteEncontrado.get();

                    System.out.println("Cliente encontrado con cuentas: " + c.getDni());
                    if (c.getCuentas() == null || c.getCuentas().isEmpty()) {
                        System.out.println("El cliente tiene cuentas vacías o null");
                    } else {
                        for (Cuenta cuenta : c.getCuentas()) {
                            System.out.println("Cuenta: " + cuenta.getNroCuenta() + " Saldo: " + cuenta.getSaldo());
                        }
                    }

                    txtDni1.setText(c.getDni());
                    txtNombre.setText(c.getNombre());

                    if (c.getSexo() == 'F') {
                        rbtnFem.setSelected(true);
                        rbtnMasc.setEnabled(false);
                    } else {
                        rbtnMasc.setSelected(true);
                        rbtnFem.setEnabled(false);
                    }

                    sliEdad.setValue(c.getEdad());
                    txtEdad.setText(String.valueOf(c.getEdad()));

                    Editar(false);
                    return;
                }
            }

            // Si no se encontró
            JOptionPane.showMessageDialog(this, "Usted no tiene cuenta."
                    + "\n Por favor registre sus datos."
                    + "\n Si desea, puede solicitar la creacion de una cuenta en su turno de atencion");
            txtDni.setText("");
            Editar(true);
            txtDni1.requestFocus();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void txtDniKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDniKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();

        if (!Character.isDigit(c)) {
            evt.consume();
        }

        if (txtDni.getText().length() >= 8) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDniKeyTyped

    private void txtDni1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDni1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDni1ActionPerformed

    void Editar(boolean editar) {
        txtDni1.setEditable(editar);
        txtNombre.setEditable(editar);
        rbtnFem.setEnabled(editar);
        rbtnMasc.setEnabled(editar);
        sliEdad.setEnabled(editar);
    }

    void Bloquear(boolean editar) {
        txtNombre.setEditable(editar);
        rbtnFem.setEnabled(editar);
        rbtnMasc.setEnabled(editar);
        sliEdad.setEnabled(editar);
    }

    void limpiar() {
        txtDni1.setText("");
        txtNombre.setText("");
        btnGrupo.clearSelection();
        sliEdad.setValue(50);
        txtEdad.setText("");
    }

    public static void main(String args[]) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmInsertar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelBBVA;
    private javax.swing.JButton btnBuscar;
    private javax.swing.ButtonGroup btnGrupo;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel panelcuenta;
    private javax.swing.JPanel panelregistro;
    private javax.swing.JRadioButton rbtnFem;
    private javax.swing.JRadioButton rbtnMasc;
    private javax.swing.JSlider sliEdad;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtDni1;
    private javax.swing.JLabel txtEdad;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
    //private Cliente cliente;

}
