package Red;

import Beans.Cliente;
import Beans.Cuenta;
import Beans.Movimiento;
import DAO.ArchivoDAO;
import Logic.BancoLogic;
import Logic.CuentaLogic;
import Servidor_Front_End.FrmServidor;

import java.io.*;
import java.net.*;
import java.text.ParseException;
import java.util.*;

public class ServidorBanco {

    private ServerSocket servidor;
    private final List<Socket> clientes = Collections.synchronizedList(new ArrayList<>());
    private static final List<Cliente> colaClientes = Collections.synchronizedList(new ArrayList<>());

    private static final List<String[]> llamadasTelevisor = Collections.synchronizedList(new ArrayList<>());
    private static final List<ObjectOutputStream> televisoresConectados = Collections.synchronizedList(new ArrayList<>());

    private static FrmServidor frmServidor;
    private static int contadorVentanillas = 0;
    private static int contadorClientes = 0;

    public static void setFrmServidor(FrmServidor frm) {
        frmServidor = frm;
    }

    public void iniciar() throws ParseException {
        try {
            int puerto = 5000;
            servidor = new ServerSocket(puerto);
            log("Servidor iniciado en puerto " + puerto + "...");

            List<Cliente> clientesPersistidos = ArchivoDAO.cargarClientesConCuenta();
            BancoLogic.listarClieCuen().clear();
            BancoLogic.listarClieCuen().addAll(clientesPersistidos);

            colaClientes.clear();

            log("---------------------------------------------------");
            log("✔ " + clientesPersistidos.size() + " clientes cargados desde archivo.");
            log("---------------------------------------------------");

            while (true) {
                Socket socket = servidor.accept();
                clientes.add(socket);
                new Thread(new ManejadorCliente(socket)).start();
            }
        } catch (IOException e) {
            log("Error al iniciar servidor: " + e.getMessage());
        }
    }

    private static void log(String mensaje) {
        if (frmServidor != null) {
            frmServidor.agregarMensaje(mensaje);
        }
    }

    class ManejadorCliente implements Runnable {

        private final Socket socket;
        private String tipoCliente;

        public ManejadorCliente(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream()); ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {

                tipoCliente = identificarTipoConexion();
                log(tipoCliente + " conectado: " + socket.getInetAddress());

                Object obj;
                while ((obj = in.readObject()) != null) {
                    if (obj instanceof Mensaje mensaje) {
                        manejarMensaje(mensaje, out);
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                log(tipoCliente + " desconectado.");
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }
        }

        private String identificarTipoConexion() {
            if (contadorVentanillas <= contadorClientes) {
                contadorVentanillas++;
                return "Ventanilla [" + contadorVentanillas + "]";
            } else {
                contadorClientes++;
                return "Cliente";
            }
        }

        private void manejarMensaje(Mensaje mensaje, ObjectOutputStream out) throws IOException {
            switch (mensaje.getTipo()) {
                case "IDENTIFICACION": {
                    String tipoRecibido = (String) mensaje.getContenido();
                    if (tipoRecibido.startsWith("VENTANILLA")) {
                        tipoCliente = "Ventanilla [" + contadorVentanillas + "]";
                    } else if (tipoRecibido.startsWith("TELEVISOR")) {
                        tipoCliente = "Televisor";
                        televisoresConectados.add(out);
                    } else {
                        tipoCliente = "Cliente";
                    }
                    break;
                }

                case "INSERTAR_CLIENTE": {
                    Cliente clienteRecibido = (Cliente) mensaje.getContenido();
                    Cliente clienteDesdeArchivo = null;//Busca en listarClieCuen (clientes cargados desde archivo, con cuentas)
                    for (Cliente c : BancoLogic.listarClieCuen()) {
                        if (c.getDni().equalsIgnoreCase(clienteRecibido.getDni())) {
                            clienteDesdeArchivo = c;
                            break;
                        }
                    }

                    final Cliente clienteFinal = (clienteDesdeArchivo != null) ? clienteDesdeArchivo : clienteRecibido;

                    boolean yaEnCola = colaClientes.stream()
                            .anyMatch(c -> c.getDni().equalsIgnoreCase(clienteFinal.getDni()));

                    if (!yaEnCola) {
                        BancoLogic.registrarCliente(clienteFinal);
                        colaClientes.add(clienteFinal);
                        log("Verificando cliente que se insertara en la cola:");
                        log("DNI: " + clienteFinal.getDni());
                        log("Nombre: " + clienteFinal.getNombre());
                        log("Sexo: " + clienteFinal.getSexo());
                        log("Edad: " + clienteFinal.getEdad());
                        if (clienteFinal.getCuentas() == null) {
                            log("clienteFinal.getCuentas() es null");
                        } else {
                            log("Total de cuentas: " + clienteFinal.getCuentas().size());
                            for (Cuenta cuenta : clienteFinal.getCuentas()) {
                                log("   Cuenta: " + cuenta.getNroCuenta() + " | Saldo: " + cuenta.getSaldo());
                                if (cuenta.getMovimientos() != null) {
                                    for (Movimiento m : cuenta.getMovimientos()) {
                                        log("       " + m.getTipo() + " | " + m.getMonto());
                                    }
                                } else {
                                    log("       La cuenta no tiene lista de movimientos");
                                }
                            }
                        }
                        log("Cliente insertado en la cola: " + clienteFinal.getDni() + " con cuentas: "
                                + (clienteFinal.getCuentas() != null ? clienteFinal.getCuentas().size() : 0));
                    } else {
                        log("Cliente ya esta en la cola: " + clienteFinal.getDni());
                    }
                    break;
                }

                case "OBTENER_COLA": {
                    // Mostrar los clientes y sus cuentas antes de enviarlos
                    for (Cliente c : colaClientes) {
                        log("Enviando cliente en cola: " + c.getDni()
                                + " | Cuentas: " + (c.getCuentas() == null ? "null" : c.getCuentas().size()));
                        if (c.getCuentas() != null) {
                            for (Cuenta cuenta : c.getCuentas()) {
                                log("   Cuenta: " + cuenta.getNroCuenta() + " | Saldo: " + cuenta.getSaldo());
                                if (cuenta.getMovimientos() != null) {
                                    for (Movimiento m : cuenta.getMovimientos()) {
                                        log("        " + m.getTipo() + " | " + m.getMonto());
                                    }
                                } else {
                                    log("        La cuenta no tiene lista de movimientos");
                                }
                            }
                        }
                    }

                    Mensaje respuesta = new Mensaje("RESPUESTA_COLA", new ArrayList<>(colaClientes));
                    out.writeObject(respuesta);
                    out.flush();
                    break;
                }

                case "ATENDER_CLIENTE": {
                    String dni = (String) mensaje.getContenido();
                    boolean removidoDeCola = colaClientes.removeIf(c -> c.getDni().equalsIgnoreCase(dni));
                    boolean removidoSimple = BancoLogic.retirarCliente(dni);
                    boolean exito = removidoDeCola || removidoSimple;
                    log("Cliente retirado: " + dni + " | cola = " + removidoDeCola + " | simple = " + removidoSimple);
                    log("Cola actual del servidor:");
                    colaClientes.forEach(c -> log(c.getDni()));
                    if (exito) {
                        out.writeObject(new Mensaje("CLIENTE_ATENDIDO", null));
                    } else {
                        out.writeObject(new Mensaje("ERROR", "No se pudo retirar el cliente"));
                    }
                    break;
                }

                case "CREAR_CUENTA": {
                    try {
                        Object[] datosCuenta = (Object[]) mensaje.getContenido();
                        String dniCuenta = (String) datosCuenta[0];
                        Cuenta cuenta = (Cuenta) datosCuenta[1];
                        boolean creada = BancoLogic.agregarCuentaCliente(dniCuenta, cuenta);

                        if (creada) {
                            colaClientes.removeIf(c -> c.getDni().equals(dniCuenta));
                            for (Cliente c : BancoLogic.listarClieCuen()) {
                                if (c.getDni().equals(dniCuenta)) {
                                    colaClientes.add(c);
                                    break;
                                }
                            }
                            ArchivoDAO.guardarClientesConCuenta(BancoLogic.listarClieCuen());
                            for (int i = 0; i < colaClientes.size(); i++) {
                                Cliente c = colaClientes.get(i);
                                if (c.getDni().equalsIgnoreCase(dniCuenta)) {
                                    Cliente actualizado = null;
                                    for (Cliente cli : BancoLogic.listarClieCuen()) {
                                        if (cli.getDni().equalsIgnoreCase(dniCuenta)) {
                                            actualizado = cli;
                                            break;
                                        }
                                    }
                                    if (actualizado != null) {
                                        colaClientes.set(i, actualizado); 
                                    }
                                    break;
                                }
                            }
                            out.writeObject(new Mensaje("CUENTA_CREADA", null));
                            log("Cuenta creada para: " + dniCuenta);
                        } else {
                            out.writeObject(new Mensaje("ERROR", "No se pudo vincular la cuenta."));
                        }
                    } catch (Exception e) {
                        out.writeObject(new Mensaje("ERROR", "Excepcion al crear cuenta: " + e.getMessage()));
                    }
                    break;
                }

                case "OBTENER_CLIENTES_CON_CUENTA": {
                    try {
                        List<Cliente> clientesCuenta = BancoLogic.listarClieCuen();
                        out.writeObject(new Mensaje("RESPUESTA_CLIENTES_CON_CUENTA", new ArrayList<>(clientesCuenta)));
                    } catch (Exception e) {
                        out.writeObject(new Mensaje("ERROR", "Error al obtener clientes con cuenta: " + e.getMessage()));
                    }
                    break;
                }

                case "OBTENER_CLIENTE_POR_DNI": {
                    String dni = (String) mensaje.getContenido();
                    Cliente clienteEncontrado = null;

                    // Buscar en clientes con cuenta
                    for (Cliente c : BancoLogic.listarClieCuen()) {
                        if (c.getDni().equals(dni)) {
                            clienteEncontrado = c;
                            break;
                        }
                    }

                    // Si no está, buscar en cola
                    if (clienteEncontrado == null) {
                        for (Cliente c : colaClientes) {
                            if (c.getDni().equals(dni)) {
                                clienteEncontrado = c;
                                break;
                            }
                        }
                    }

                    if (clienteEncontrado != null) {
                        //
                        if (clienteEncontrado.getCuentas() == null) {
                            for (Cuenta cuenta : clienteEncontrado.getCuentas()) {
                                if (cuenta.getMovimientos() == null) {
                                    cuenta.setMovimientos(new ArrayList<>());
                                }
                            }
                        }
                        out.writeObject(new Mensaje("CLIENTE_ENCONTRADO", clienteEncontrado));
                    } else {
                        out.writeObject(new Mensaje("CLIENTE_NO_ENCONTRADO", null));
                    }
                    break;
                }

                case "REPORTE": {
                    ArrayList<Integer> reporte = new ArrayList<>();
                    reporte.add(BancoLogic.TotalClientes());
                    reporte.add(BancoLogic.contarM());
                    reporte.add(BancoLogic.contarF());
                    reporte.add(BancoLogic.edadM());
                    out.writeObject(reporte);
                    break;
                }

                case "DEPOSITAR": {
                    Object[] data = (Object[]) mensaje.getContenido();
                    String dniD = (String) data[0];
                    String nroCuenta = (String) data[1];
                    double monto = (double) data[2];
                    Cliente clienteD = BancoLogic.listarClieCuen().stream()
                            .filter(c -> c.getDni().equalsIgnoreCase(dniD))
                            .findFirst().orElse(null);
                    Cuenta cuenta = null;
                    if (clienteD != null) {
                        cuenta = clienteD.getCuentas().stream()
                                .filter(c -> c.getNroCuenta().equalsIgnoreCase(nroCuenta))
                                .findFirst().orElse(null);
                    }
                    boolean exito = cuenta != null && CuentaLogic.Deposito(cuenta, monto);
                    if (exito) {
                        ArchivoDAO.guardarClientesConCuenta(BancoLogic.listarClieCuen());
                    }
                    out.writeObject(exito);
                    break;
                }

                case "RETIRAR": {
                    Object[] data = (Object[]) mensaje.getContenido();
                    String dniR = (String) data[0];
                    String nroCuenta = (String) data[1];
                    double monto = (double) data[2];
                    Cliente clienteR = BancoLogic.listarClieCuen().stream()
                            .filter(c -> c.getDni().equalsIgnoreCase(dniR))
                            .findFirst().orElse(null);
                    Cuenta cuenta = null;
                    if (clienteR != null) {
                        cuenta = clienteR.getCuentas().stream()
                                .filter(c -> c.getNroCuenta().equalsIgnoreCase(nroCuenta))
                                .findFirst().orElse(null);
                    }
                    boolean exito = cuenta != null && cuenta.getSaldo() >= monto && CuentaLogic.Retiro(cuenta, monto);
                    if (exito) {
                        ArchivoDAO.guardarClientesConCuenta(BancoLogic.listarClieCuen());
                    }
                    out.writeObject(exito);
                    break;
                }

                case "LLAMAR_CLIENTE": {
                    String[] datos = (String[]) mensaje.getContenido();

                    synchronized (llamadasTelevisor) {
                        if (llamadasTelevisor.size() >= 2) {
                            llamadasTelevisor.remove(0); // Mantener solo 2 últimas
                        }
                        llamadasTelevisor.add(datos);
                    }

                    // Notificar a todos los televisores conectados
                    for (ObjectOutputStream tvOut : televisoresConectados) {
                        try {
                            tvOut.writeObject(new Mensaje("ACTUALIZAR_TELEVISOR", new ArrayList<>(llamadasTelevisor)));
                            tvOut.flush();
                        } catch (IOException ex) {
                            log("No se pudo actualizar un televisor: " + ex.getMessage());
                        }
                    }

                    break;
                }

            }
        }
    }
}
