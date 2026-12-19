package Logic;

import Beans.Cuenta;
import Beans.Movimiento;
import DAO.CuentaDAO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CuentaLogic {

    private static CuentaDAO ocuenta = new CuentaDAO();

    public static Cuenta crearCuenta() {
        return ocuenta.crearCuenta();
    }

    public static Cuenta BuscarCuenta(String nroCuenta) {
        return ocuenta.BuscarCuenta(nroCuenta);
    }

    public static boolean Deposito(Cuenta cuenta, double saldo) {
        return ocuenta.Deposito(cuenta, saldo);
    }

    public static boolean Retiro(Cuenta cuenta, double saldo) {
        return ocuenta.Retirar(cuenta, saldo);
    }

    public static List<Cuenta> listar() {
        return ocuenta.ListarC();
    }

    public static List<Movimiento> ListarM(Cuenta cuenta) {
        return ocuenta.ListarM(cuenta);
    }
    

    public static DefaultTableModel Movimiento(Cuenta cuenta) {
        String[] title = {"Fecha", "Tipo", "Monto"};
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(title);
        List<Movimiento> listita = ocuenta.ListarM(cuenta);
        Object[] fila = new Object[model.getColumnCount()];
        for (int i = 0; i < listita.size(); i++) {
            fila[0] = listita.get(i).getFecha();
            fila[1] = listita.get(i).getTipo();
            fila[2] = listita.get(i).getMonto();
            model.addRow(fila);
        }
        return model;
    }
    
    public static void registrarCuentaDesdeArchivo(Cuenta cuenta) {
        if (cuenta != null) {
            boolean existe = ocuenta.ListarC().stream()
                    .anyMatch(c -> c.getNroCuenta().equals(cuenta.getNroCuenta()));

            if (!existe) {
                if (cuenta.getMovimientos() == null){//
                    cuenta.setMovimientos(new ArrayList<>());//
                }
                ocuenta.ListarC().add(cuenta);
            }
        }
    }
    
}