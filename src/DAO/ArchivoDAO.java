package DAO;

import Beans.Cliente;
import Beans.Cuenta;
import Beans.Movimiento;
import Logic.CuentaLogic;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ArchivoDAO {

    private static final String ARCHIVO = "clientes_cuenta.txt";

    public static void guardarClientesConCuenta(List<Cliente> clientes) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            SimpleDateFormat date = new SimpleDateFormat("dd//MM/yy - HH:mm");
            for (Cliente cliente : clientes) {
                pw.println("CLIENTE: " + cliente.getDni()
                        + "\nNombre: " + cliente.getNombre()
                        + "\nSexo: " + cliente.getSexo()
                        + "\nEdad: " + cliente.getEdad());

                for (Cuenta cuenta : cliente.getCuentas()) {
                    pw.println("CUENTA:" + cuenta.getNroCuenta()
                            + "\nSaldo:" + cuenta.getSaldo());

                    for (Movimiento mov : cuenta.getMovimientos()) {
                        String fecha = date.format(mov.getFecha());
                        pw.println("MOVIMIENTO: " + fecha
                                + "\nTipo de operacion: " + mov.getTipo()
                                + "\nMonto: " + mov.getMonto());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar en TXT: " + e.getMessage());
        }
    }

    public static List<Cliente> cargarClientesConCuenta() throws ParseException {
        List<Cliente> clientes = new ArrayList<>();
        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("Archivo no existe. Se creará uno nuevo.");
            return clientes;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            Cliente clienteActual = null;
            Cuenta cuentaActual = null;
            SimpleDateFormat date = new SimpleDateFormat("dd//MM/yy - HH:mm");

            while ((linea = br.readLine()) != null) {
                if (linea.startsWith("CLIENTE: ")) {
                    String dni = linea.substring(9).trim();
                    String nombreLinea = br.readLine();
                    String nombre = nombreLinea.substring(8).trim();
                    String sexoLinea = br.readLine();
                    char sexo = sexoLinea.substring(6).trim().charAt(0);
                    String edadLinea = br.readLine();
                    int edad = Integer.parseInt(edadLinea.substring(6).trim());

                    clienteActual = new Cliente(dni, nombre, sexo, edad);
                    clientes.add(clienteActual);
                } else if (linea.startsWith("CUENTA:")) {
                    String nroCuenta = linea.substring(7).trim();
                    String saldoLinea = br.readLine();
                    double saldo = Double.parseDouble(saldoLinea.substring(6).trim());

                    cuentaActual = new Cuenta();
                    cuentaActual.setNroCuenta(nroCuenta);
                    cuentaActual.setSaldo(saldo);
                    cuentaActual.setMovimientos(new ArrayList<>()); // Inicializar movimientos

                    if (clienteActual != null) {
                        clienteActual.agregarCuenta(cuentaActual);
                    }
                } else if (linea.startsWith("MOVIMIENTO: ")) {
                    String fechaStr = linea.substring(12).trim();
                    Date fecha = date.parse(fechaStr);

                    String tipoLinea = br.readLine();
                    String tipo = tipoLinea.substring(19).trim();

                    String montoLinea = br.readLine();
                    double monto = Double.parseDouble(montoLinea.substring(6).trim());

                    Movimiento mov = new Movimiento(monto);
                    mov.setTipo(tipo);
                    mov.setFecha(fecha);

                    if (cuentaActual != null) {
                        cuentaActual.getMovimientos().add(mov);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer TXT: " + e.getMessage());
        }

        // Registrar cuentas en CuentaLogic
        for (Cliente cli : clientes) {
            if (cli.getCuentas() != null) {
                for (Cuenta cuenta : cli.getCuentas()) {
                    CuentaLogic.registrarCuentaDesdeArchivo(cuenta);
                }
            }
        }

        System.out.println("Clientes cargados: " + clientes.size());
        return clientes;
    }
}