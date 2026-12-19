package Beans;

import java.io.Serializable;

public class Ticket implements Serializable {
    private Cliente cliente;
    private String tipo;
    private double saldo;
    private String numero;

    public Ticket(Cliente cliente, String tipo, String numero) {
        this.cliente = cliente;
        this.tipo = tipo;
        this.saldo = saldo;
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getTipo() {
        return tipo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }
    
    @Override
    public String toString() {
        return "Ticket = " + numero + 
                "\nCliente = " + cliente.getDni() + 
                "\ntipo = " + tipo;
    }
}