package RetirarDinero;

public class Cuenta {

    // Datos quemados
    private final String nombreCliente = "Óscar Mauricio Areiza";
    private final String numeroCuenta = "123456789";
    private final double cantidadDinero = 1100.00;

    // Constructor vacío, no se necesita pasar parámetros
    public Cuenta() {
    }

    // Getters
    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getCantidadDinero() {
        return cantidadDinero;
    }
}