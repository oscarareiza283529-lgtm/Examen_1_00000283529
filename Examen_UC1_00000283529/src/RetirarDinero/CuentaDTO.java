package RetirarDinero;

public class CuentaDTO {

    private String nombreCliente;
    private String numeroCuenta;
    private double cantidadDinero;

    public CuentaDTO() {
    }

    public CuentaDTO(String nombreCliente, String numeroCuenta, double cantidadDinero) {
        this.nombreCliente = nombreCliente;
        this.numeroCuenta = numeroCuenta;
        this.cantidadDinero = cantidadDinero;
    }

    // Getters y Setters
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getCantidadDinero() {
        return cantidadDinero;
    }

    public void setCantidadDinero(double cantidadDinero) {
        this.cantidadDinero = cantidadDinero;
    }
}