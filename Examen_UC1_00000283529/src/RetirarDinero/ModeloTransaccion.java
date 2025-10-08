package RetirarDinero;

public class ModeloTransaccion {

    private Cuenta cuenta;
    private ShowInfo showInfo; // Referencia para el patrón Observer

    public ModeloTransaccion(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public void setShowInfo(ShowInfo showInfo) {
        this.showInfo = showInfo;
    }

    /**
     * Calcula la comisión del retiro (15% del monto).
     */
    public double comisionPorRetiro(double montoRetiro) {
        return montoRetiro * 0.15;
    }

    /**
     * Valida si la cuenta tiene saldo suficiente para cubrir el monto y la comisión.
     * Si no tiene, deberá notificar (a través del Controlador) un mensaje de error.
     */
    public boolean validarCantidad(double monto) {
        double comision = comisionPorRetiro(monto);
        boolean suficiente = monto + comision <= cuenta.getCantidadDinero();

        // NUEVO: enviar mensaje al JTextArea vía ShowInfo
        if (showInfo != null) {
            String mensaje = "\n" + "\n"+ "\n" + "DINERO DISPONIBLE EN LA CUENTA: " + "\n" + cuenta.getCantidadDinero() + "\n"+
                    "\nCOMISIÓN POR RETIRO: " + comision ;
            showInfo.mostrarInfo(mensaje);
        }

        return suficiente;
    }

    /**
     * Genera la factura final del retiro y notifica a la vista mediante ShowInfo.
     */
    public void generarFactura(double montoRetiro, double comision, String opcionRetiro) {
        if (showInfo != null) {
            String ultimosDigitos = cuenta.getNumeroCuenta()
                    .substring(cuenta.getNumeroCuenta().length() - 4);
            double total = montoRetiro + comision;

            StringBuilder factura = new StringBuilder();
            factura.append("  === FACTURA DE RETIRO ===\n" + "\n");
            factura.append("Cliente: ").append(cuenta.getNombreCliente()).append("\n" + "\n" );
            factura.append("Cuenta N°: ****").append(ultimosDigitos).append("\n"+ "\n");
            factura.append("\n");
            factura.append("Monto retirado:                     +").append(montoRetiro).append("\n" + "\n");
            factura.append("Comisión (15%):                    +").append(comision).append("\n" + "\n");
            factura.append("_____________________________" + "\n");
            factura.append("Total cargado:                      ").append(total).append("\n");

            showInfo.mostrarInfo(factura.toString());
        }

    }
}
