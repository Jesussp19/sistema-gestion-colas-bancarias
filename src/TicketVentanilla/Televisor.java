
package TicketVentanilla;

import Red.ClienteSocket;
import Red.ConexionGlobal;
import Red.Mensaje;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JOptionPane;

public class Televisor extends javax.swing.JFrame {

    public Televisor() {
        ConexionGlobal.conectar("TELEVISOR", "localhost");

        initComponents();
        pantalla.setLayout(new BorderLayout());
        setExtendedState(6);
        String ruta = "C:\\Users\\Windows 10\\OneDrive\\Documentos\\Algoritmos 4to ciclo\\videobbva.mp4"; // Ajusta según tu ubicación en tu pc
        Reproductor r = new Reproductor();
        r.reproducir(pantalla, ruta);
        escucharServidor();
    }

    private void escucharServidor() {
        try {
            ClienteSocket socket = ConexionGlobal.getCliente();
            new Thread(() -> {
                try {
                    while (true) {
                        Object respuesta = socket.recibirRespuesta();
                        if (respuesta instanceof Mensaje mensaje) {
                            if ("ACTUALIZAR_TELEVISOR".equals(mensaje.getTipo())) {
                                List<String[]> datos = (List<String[]>) mensaje.getContenido();

                                for (int i = 0; i < datos.size(); i++) {
                                    String[] fila = datos.get(i); 
                                    if (i == 0) {
                                        Ventanilla1.setText("VENT " + fila[0]);
                                        Ticket1.setText(fila[1]);
                                    } else if (i == 1) {
                                        Ventanilla2.setText("VENT " + fila[0]);
                                        Ticket2.setText(fila[1]);
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error en televisor: " + e.getMessage());
                }
            }).start();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al conectar al servidor: " + ex.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pantalla = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        Ticket4 = new javax.swing.JLabel();
        Ticket3 = new javax.swing.JLabel();
        Ticket1 = new javax.swing.JLabel();
        Ventanilla4 = new javax.swing.JLabel();
        Ventanilla3 = new javax.swing.JLabel();
        Ticket2 = new javax.swing.JLabel();
        Ventanilla2 = new javax.swing.JLabel();
        Ventanilla1 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pantalla.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pantallaLayout = new javax.swing.GroupLayout(pantalla);
        pantalla.setLayout(pantallaLayout);
        pantallaLayout.setHorizontalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 740, Short.MAX_VALUE)
        );
        pantallaLayout.setVerticalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 410, Short.MAX_VALUE)
        );

        jPanel1.add(pantalla, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 20, 740, 410));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Z_Imagenes/logoBBVA.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 390, -1, -1));

        jPanel2.setBackground(new java.awt.Color(0, 102, 153));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 102, 153));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("N° TICKET");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, 259, 40));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 102, 153));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("VENTANILLA");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 259, 90));
        jPanel3.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, -1, -1));

        jSeparator4.setForeground(new java.awt.Color(0, 102, 153));
        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel3.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 0, 20, 130));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 520, 130));
        jPanel2.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 520, 40));

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel2.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 110, -1, -1));

        jSeparator6.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator6.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel2.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 120, 640));

        jSeparator7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jSeparator7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 520, 20));

        jSeparator8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jSeparator8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 520, 30));

        Ticket4.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ticket4.setForeground(new java.awt.Color(255, 255, 255));
        Ticket4.setText("-----------");
        jPanel2.add(Ticket4, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 610, 190, 100));

        Ticket3.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ticket3.setForeground(new java.awt.Color(255, 255, 255));
        Ticket3.setText("----------");
        jPanel2.add(Ticket3, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 450, 170, 100));

        Ticket1.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ticket1.setForeground(new java.awt.Color(255, 255, 255));
        Ticket1.setText("-----------");
        jPanel2.add(Ticket1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 190, 100));

        Ventanilla4.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ventanilla4.setForeground(new java.awt.Color(255, 255, 255));
        Ventanilla4.setText("-----------");
        jPanel2.add(Ventanilla4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 610, 190, 100));

        Ventanilla3.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ventanilla3.setForeground(new java.awt.Color(255, 255, 255));
        Ventanilla3.setText("-----------");
        jPanel2.add(Ventanilla3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 450, 190, 100));

        Ticket2.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ticket2.setForeground(new java.awt.Color(255, 255, 255));
        Ticket2.setText("-----------");
        jPanel2.add(Ticket2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 300, 190, 100));

        Ventanilla2.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ventanilla2.setForeground(new java.awt.Color(255, 255, 255));
        Ventanilla2.setText("-----------");
        jPanel2.add(Ventanilla2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 300, 190, 100));

        Ventanilla1.setFont(new java.awt.Font("Tw Cen MT", 0, 48)); // NOI18N
        Ventanilla1.setForeground(new java.awt.Color(255, 255, 255));
        Ventanilla1.setText("-----------");
        jPanel2.add(Ventanilla1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 190, 100));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 520, 740));

        jSeparator5.setForeground(new java.awt.Color(0, 102, 153));
        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel1.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, -20, 40, 750));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1920, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

  
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new Televisor().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Ticket1;
    private javax.swing.JLabel Ticket2;
    private javax.swing.JLabel Ticket3;
    private javax.swing.JLabel Ticket4;
    private javax.swing.JLabel Ventanilla1;
    private javax.swing.JLabel Ventanilla2;
    private javax.swing.JLabel Ventanilla3;
    private javax.swing.JLabel Ventanilla4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JPanel pantalla;
    // End of variables declaration//GEN-END:variables
}
