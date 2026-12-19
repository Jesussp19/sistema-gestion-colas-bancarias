package Red;

import java.io.*;
import java.net.*;

public class ClienteSocket {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    public ClienteSocket(String ip, int puerto) throws IOException {
        socket = new Socket(ip, puerto);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    public void enviarMensaje(Mensaje mensaje) throws IOException {
        out.writeObject(mensaje);
        out.flush();
    }

    public Object recibirRespuesta() throws IOException, ClassNotFoundException {
        return in.readObject();
    }

    public void cerrar() throws IOException {
        socket.close();
    }
}