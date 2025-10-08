package RetirarDinero;

import javax.swing.*;

public class ControladorRetiro {

    private ModeloTransaccion modelo;
    private JButton botonRetirar;

    public ControladorRetiro(Cuenta cuenta, JButton botonRetirar) {
        this.modelo = new ModeloTransaccion(cuenta);
        this.botonRetirar = botonRetirar;
    }

    public ModeloTransaccion getModelo() {
        return modelo;
    }

    /**
     * Procesa la opción seleccionada (op1 - op5).
     * Calcula la comisión, valida la cantidad y notifica al modelo.
     */
    public void procesarOpcionRetiro(double montoRetiro, String opcionRetiro) {
        double comision = modelo.comisionPorRetiro(montoRetiro);
        boolean valido = modelo.validarCantidad(montoRetiro);

        if (valido) {
            botonRetirar.setEnabled(true); // habilita op6
        } else {
            JOptionPane.showMessageDialog(null,
                    "Cantidad insuficiente, pruebe otra opción",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Ejecuta el retiro final (op6) con confirmación.
     */
    public void ejecutarRetiro(double montoRetiro, String opcionRetiro) {
        double comision = modelo.comisionPorRetiro(montoRetiro);
        int respuesta = JOptionPane.showConfirmDialog(
                null,
                "¿Estás seguro de Retirar ese monto?",
                "Confirmación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            modelo.generarFactura(montoRetiro, comision, opcionRetiro);
        }
    }

    /**
     * Permite que la Vista se registre como observadora del Modelo.
     */
    public void setShowInfo(ShowInfo showInfo) {
        modelo.setShowInfo(showInfo);
    }

}
