package Logic;

import Beans.Cliente;
import Beans.Cuenta;
import Beans.Ticket;
import DAO.BancoDAO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;

public class BancoLogic {

    public static BancoDAO obanco = new BancoDAO();

    public static int Buscar(String dni) {
        return obanco.Buscar(dni);
    }

    public static boolean registrarCliente(Cliente cli) {
        return obanco.registrarCliente(cli);
    }

    public static boolean agregarCuentaCliente(String dni, Cuenta cuenta) {
        return obanco.agregarCuentaCliente(dni, cuenta);
    }

    public static boolean retirarCliente(String dni) {
        return obanco.retirarCliente(dni);
    }

    public static int BuscarClieCuenta(String dni) {
        return obanco.BuscarCliCuenta(dni);
    }

    public static ArrayList<Cliente> listar() {
        return obanco.listarClienteSimple();
    }

    public static ArrayList<Cliente> listarClieCuen() {
        return obanco.listarCliCue();
    }

    public static int contarM() {
        return obanco.contarM();
    }

    public static int contarF() {
        return obanco.contarF();
    }

    public static int edadM() {
        return obanco.EdadM();
    }

    public static int TotalClientes() {
        return obanco.Total();
    }

    public static Ticket numTicket(Cliente cliente) {
        return obanco.NumTicket(cliente);
    }

    public static double saldoDeCuentas(String dni) {
        return obanco.SaldoTotal(dni);
    }

    public List<Cliente> numOrden() {
        return obanco.numOrden();
    }

    public List<String> listarTicket() {
        return obanco.listarTicket();
    }

    public static DefaultListModel ColaListar() {
        DefaultListModel model = new DefaultListModel();
        List<String> tickets = obanco.listarTicket(); // ✅ Tickets ya ordenados por prioridad
        for (String T : tickets) {
            model.addElement(T);
        }
        return model;
    }

    public static DefaultComboBoxModel Cuentas(Cliente cliente) {
        DefaultComboBoxModel combito = new DefaultComboBoxModel();

        if (cliente != null && cliente.getCuentas() != null) {
            for (Cuenta cuenta : cliente.getCuentas()) {
                // Verificar que la cuenta no sea nula antes de añadir
                if (cuenta != null && cuenta.getNroCuenta() != null) {
                    combito.addElement(cuenta.getNroCuenta());
                }
            }
        } else {
            System.out.println("⚠ cliente o cliente.getCuentas() es null");
        }

        return combito;
    }

    public static Cliente obtenerClienteConCuenta(String dni) {
        for (Cliente c : listarClieCuen()) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                return c;
            }
        }
        return null;
    }

    public static Cliente obtenerClienteTicket(String numTicket) {
        for (Cliente cliente : obanco.numOrden()) {
            if (cliente.getTicket().getNumero().equals(numTicket)) {
                return cliente;
            }
        }
        return null;
    }

}