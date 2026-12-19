package Beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cliente implements Serializable {

    private String dni;
    private String nombre;
    private char sexo;
    private int edad;
    private List<Cuenta> cuentas;
    private Ticket ticket;

    public Cliente(String dni, String nombre, char sexo, int edad) {
        this.dni = dni;
        this.nombre = nombre;
        this.sexo = sexo;
        this.edad = edad;
        this.cuentas = new ArrayList<>();
    }

    public Cliente(String dni, String nombre, char sexo, int edad, Cuenta cuentas) {
        this(dni, nombre, sexo, edad);
        this.cuentas = new ArrayList<>();
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public char getSexo() {
        return sexo;
    }

    public int getEdad() {
        return edad;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    // Cuentas creadas le agregas a este cliente
    public void agregarCuenta(Cuenta cuenta) {
        if (cuentas == null) {
            cuentas = new ArrayList<>();
        }
        cuentas.add(cuenta);
    }

    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
    
    

    @Override
    public String toString() {
        return """
               Cliente 
               dni = """ + dni + 
                "\nnombre = " + nombre + 
                "\nsexo = " + sexo + 
                "\nedad = " + edad + 
                "\ncuentas = " + cuentas;
    }
}