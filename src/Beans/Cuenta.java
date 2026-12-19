package Beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cuenta implements Serializable{

    private String nroCuenta;
    private double saldo;
    private List<Movimiento> movimientos;

    public Cuenta() {
        this.nroCuenta = generar_num_cuenta();
        this.saldo = 0.0;
        this.movimientos = new ArrayList<>();
        crearMovimiento();
    }

    private String generar_num_cuenta() {
        StringBuilder nuevoNumero = new StringBuilder();
        nuevoNumero.append(100000 + (int) (Math.random() * 900000));
        return nuevoNumero.toString();
    }

    // "Se iniciliza" el movimiento
    private void crearMovimiento() {
        Movimiento mov = new Movimiento(0);
        mov.setTipo("INICIO");
        movimientos.add(mov);
    }

    public String getNroCuenta() {
        return nroCuenta;
    }

    public void setNroCuenta(String nroCuenta) {
        this.nroCuenta = nroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public List<Movimiento> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }

    // Se agrega el movimiento a esta cuenta en especifico, no a todas
    public void agregarMovimiento(Movimiento movimiento) {
        if (movimiento.getTipo().equalsIgnoreCase("DEPOSITO") || movimiento.getTipo().equalsIgnoreCase("RETIRO")) {
            movimientos.add(movimiento);
        }
    }

    @Override
    public String toString() {
        return "Cuenta" +
                "\nnroCuenta = " + nroCuenta + 
                "\nsaldo=" + saldo + 
                "\nmovimientos=" + movimientos;
    }
}