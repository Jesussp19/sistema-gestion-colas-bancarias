package DAO;

import Beans.Cuenta;
import Beans.Movimiento;
import java.util.ArrayList;
import java.util.List;

public class CuentaDAO {

    private List<Cuenta> cuentas;
    private static double saldo;

    public CuentaDAO() {
        this.cuentas = new ArrayList<>();
    }

    public Cuenta crearCuenta() {
        Cuenta cuenta;
        String newNumero;
        boolean encontrado;
        do {
            encontrado = false;
            cuenta = new Cuenta();
            newNumero = cuenta.getNroCuenta();
            for (Cuenta c : cuentas) {
                if (c.getNroCuenta().equalsIgnoreCase(newNumero)) {
                    encontrado = true;
                    break;
                }
            }
        } while (encontrado); // Si encuentra un numero de cuenta existente, repite el bucle creando otro numero de cuenta
        cuentas.add(cuenta);
        return cuenta;
        //que no se repita el numero de cuenta
    }

    // si encuentra una cuenta, retorna la cuenta completa
    public Cuenta BuscarCuenta(String nroCuenta) {
        for (Cuenta cuenta : cuentas) {
            if (cuenta.getNroCuenta().equalsIgnoreCase(nroCuenta)) {
                return cuenta;
            }
        }
        return null;
    }

    public boolean Deposito(Cuenta cuenta, double monto) {
        if (monto > 0) {
            saldo = cuenta.getSaldo() + monto;
            Movimiento mov = new Movimiento(monto);// agrega el monto al movimiento
            mov.setTipo("DEPOSITO"); // muestra el tipo el monto al que se refiere
            mov.setMonto(monto);
            cuenta.getMovimientos().add(mov); //se agrega en la lista de la cuenta
            cuenta.setSaldo(saldo);
        }
        return true;
    }

    public boolean Retirar(Cuenta cuenta, double monto) {
        if (cuenta.getSaldo() >= monto) {
            saldo = cuenta.getSaldo() - monto;
            Movimiento mov = new Movimiento(monto);
            mov.setTipo("RETIRO");
            mov.setMonto(monto);
            cuenta.getMovimientos().add(mov);
            cuenta.setSaldo(saldo);

            return true;
        }
        return false;
    }

    public List<Cuenta> ListarC() {
        return cuentas;
    }

    public List<Movimiento> ListarM(Cuenta cuenta) {
        return cuenta.getMovimientos();
    }
}