package DAO;

import Beans.Cliente;
import Beans.Cuenta;
import Beans.Ticket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class BancoDAO {

    private List<Cliente> clienteSimple; //Clientes sin cuneta
    private List<Cliente> clienteCuenta;

    private List<Cliente> clienteV = new ArrayList<>();
    private List<Cliente> clienteM = new ArrayList<>();
    private List<Cliente> clienteC = new ArrayList<>();

    private int V = 0;
    private int M = 0;
    private int C = 0;

    public BancoDAO() {
        clienteSimple = new ArrayList<>();
        clienteCuenta = new ArrayList<>();
    }

    // Busca en la lista de cola, de clientes sin cuenta
    public int Buscar(String dni) {
        int pos = -1;
        for (int i = 0; i < clienteSimple.size(); i++) {
            if (clienteSimple.get(i).getDni().equalsIgnoreCase(dni)) {
                pos = i;
                break;
            }
        }
        return pos;
    }

    // retorana la posicion de la lista de donde esta el cliente con cuenta
    public int BuscarCliCuenta(String dni) {
        int pos = -1;
        for (int i = 0; i < clienteCuenta.size(); i++) {
            if (clienteCuenta.get(i).getDni().equalsIgnoreCase(dni)) {
                pos = i;
                break;
            }
        }
        return pos;
    }

    public boolean agregarCuentaCliente(String dni, Cuenta cuenta) {
        int posC = BuscarCliCuenta(dni);
        if (posC != -1) {
            clienteCuenta.get(posC).agregarCuenta(cuenta);
            return true;
        }

        int pos = Buscar(dni);
        if (pos != -1) {
            Cliente cliente = clienteSimple.get(pos);
            cliente.agregarCuenta(cuenta); //le asigna una cuenta al cliente

            clienteSimple.remove(pos);//remueve al cliente de la lista simple a la lista de clicuen
            clienteCuenta.add(cliente);

            return true;
        }
        return false;
    }

    public boolean registrarCliente(Cliente cli) {
        if (Buscar(cli.getDni()) == -1) {
            clienteSimple.add(cli);
            Ticket ticket = NumTicket(cli);
            cli.setTicket(ticket);

            if (ticket.getTipo().equals("VIP")) {
                clienteV.add(cli);
            } else if (ticket.getTipo().equals("MEDIO")) {
                clienteM.add(cli);
            } else {
                clienteC.add(cli);
            }
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "El cliente ya se encuentra en cola");
        }
        return false;
    }

    // solo retira al cliente de la cola, 
    public boolean retirarCliente(String dni) {
        int pos = Buscar(dni);
        if (pos != -1) {
            clienteSimple.remove(pos);
            return true;
        }
        return false;
    }

    public ArrayList<Cliente> listarClienteSimple() {
        return (ArrayList<Cliente>) clienteSimple;
    }

    public ArrayList<Cliente> listarCliCue() {
        return (ArrayList<Cliente>) clienteCuenta;
    }

    public int contarF() {
        int contadorF = 0;
        for (int i = 0; i < clienteSimple.size(); i++) {
            if (clienteSimple.get(i).getSexo() == 'F') {
                contadorF++;
            }
        }
        return contadorF;
    }

    public int contarM() {
        int contadorM = 0;
        for (int i = 0; i < clienteSimple.size(); i++) {
            if (clienteSimple.get(i).getSexo() == 'M') {
                contadorM++;
            }
        }
        return contadorM;
    }

    public int EdadM() {
        int vAux = 0;
        for (int i = 0; i < clienteSimple.size(); i++) {
            if (clienteSimple.get(i).getEdad() >= vAux) {
                vAux = clienteSimple.get(i).getEdad();
            }
        }
        return vAux;
    }

    public int Total() {
        return this.clienteSimple.size();
    }

    public List<Cuenta> obtenerCuentasPorDni(String dni) {
        int pos = BuscarCliCuenta(dni);
        if (pos != -1) {
            return clienteCuenta.get(pos).getCuentas();
        }
        return new ArrayList<>(); // cliente no encontrado o sin cuentas
    }

    public double SaldoTotal(String dni) {
        double total = 0;
        if (BuscarCliCuenta(dni) != -1) {
            Cliente cliente = clienteCuenta.get(BuscarCliCuenta(dni));
            if (cliente.getCuentas() != null) {

                for (Cuenta cuenta : cliente.getCuentas()) {
                    total += cuenta.getSaldo();
                }
            }

        }
        return total;
    }

    public Ticket NumTicket(Cliente cli) {
        double saldo = 0.0;
        boolean existeCuenta = false;

        int pos = BuscarCliCuenta(cli.getDni());
        if (pos != -1) {
            Cliente clienteExistente = clienteCuenta.get(pos);
            if (clienteExistente.getCuentas() != null) {
                existeCuenta = true;
                for (Cuenta cuenta : clienteExistente.getCuentas()) {
                    saldo += cuenta.getSaldo();
                }
            }
        } else {
            if (cli.getCuentas() != null) {
                existeCuenta = true;
                for (Cuenta cuenta : cli.getCuentas()) {
                    saldo += cuenta.getSaldo();
                }
            }
        }
        String tipo;
        String numTicket;
        if (!existeCuenta) {
            C++;
            tipo = "COMUN";
            numTicket = "C" + String.format("%03d", C);
        } else if (saldo >= 5000) {
            V++;
            tipo = "VIP";
            numTicket = "V" + String.format("%03d", V);

        } else {
            M++;
            tipo = "MEDIO";
            numTicket = "M" + String.format("%03d", M);
        }

        return new Ticket(cli, tipo, numTicket);
    }

    public List<Cliente> numOrden() {
        List<Cliente> orden = new ArrayList<>();
        orden.addAll(clienteV);
        orden.addAll(clienteM);
        orden.addAll(clienteC);
        return orden;
    }

    public List<String> listarTicket() {
        List<String> tickets = new ArrayList<>();
        for (Cliente cliente : numOrden()) {
            tickets.add(cliente.getTicket().getNumero()); // ✅ Devuelve solo los tickets en orden VIP → MEDIO → COMÚN
        }
        return tickets;
    }

}