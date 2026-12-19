package Red;

import java.io.IOException;
import javax.swing.JOptionPane;

public class ConexionGlobal {

    private static ClienteSocket clienteSocket;
    private static String tipoCliente;

    public static void conectar(String tipo, String ipServidor) {
        tipoCliente = tipo;
        if (clienteSocket == null) {
            try {
                clienteSocket = new ClienteSocket("LocalHost", 5000);
                System.out.println(tipo + " conectado al servidor");

                clienteSocket.enviarMensaje(new Mensaje("IDENTIFICACION", tipo));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "No se pudo conectar al servidor.\n" + e.getMessage());
                System.exit(1);
            }
        }
    }

    public static ClienteSocket getCliente() {
        return clienteSocket;
    }

    public static void cerrarConexion() {
        try {
            if (clienteSocket != null) {
                clienteSocket.cerrar();
            }
        } catch (IOException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
