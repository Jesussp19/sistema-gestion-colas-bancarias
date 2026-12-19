package Beans;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Movimiento implements Serializable {

    private Date fecha;
    private double monto;
    private String tipo;

    public Movimiento(double monto) {
        this.fecha = new Date();
        this.monto = monto;
        this.tipo = " ";
    }

    public String fechaReal() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(fecha);
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Movimiento" + 
                "\nfecha = " + fecha + 
                "\nmonto = " + monto;
    }
}