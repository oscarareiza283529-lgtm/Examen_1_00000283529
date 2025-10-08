package RetirarDinero;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ViewRetirarDinero extends JFrame {

    private JButton op1;
    private JButton op2;
    private JButton op3;
    private JButton op4;
    private JButton op5;
    private JButton op6;
    private JLabel labelTitulo;
    private JLabel JlabelMensaje;
    private JTextPane JPanelShowInfo;
    private JPanel JPanelVistaRetiro;
    private JTextArea JTextAreaShowInfo;

    public ViewRetirarDinero(){
        setTitle("Retirar dinero");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize( 1200, 800);
        setLocationRelativeTo(null);
        setVisible(true);
        setContentPane(JPanelVistaRetiro);
        // Variable para guardar último monto y opción seleccionada
        final double[] ultimoMontoSeleccionado = {0};
        final String[] ultimaOpcionSeleccionada = {""};

// Crear la cuenta y el controlador
        Cuenta cuenta = new Cuenta(); // datos quemados dentro de la clase
        ControladorRetiro controlador = new ControladorRetiro(cuenta, op6);

// Implementar ShowInfo para actualizar JPanelShowInfo
        controlador.setShowInfo(new ShowInfo() {
            @Override
            public void mostrarInfo(String mensaje) {
                JPanelShowInfo.setText(mensaje);
            }
        });

// ActionListeners para op1 a op5 con montos predefinidos
        op1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ultimoMontoSeleccionado[0] = 200;
                ultimaOpcionSeleccionada[0] = "op1";
                controlador.procesarOpcionRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });
        op2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ultimoMontoSeleccionado[0] = 400;
                ultimaOpcionSeleccionada[0] = "op2";
                controlador.procesarOpcionRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });
        op3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ultimoMontoSeleccionado[0] = 600;
                ultimaOpcionSeleccionada[0] = "op3";
                controlador.procesarOpcionRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });
        op4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ultimoMontoSeleccionado[0] = 800;
                ultimaOpcionSeleccionada[0] = "op4";
                controlador.procesarOpcionRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });
        op5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ultimoMontoSeleccionado[0] = 1000;
                ultimaOpcionSeleccionada[0] = "op5";
                controlador.procesarOpcionRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });

// ActionListener para op6 (Retirar)
        op6.setEnabled(false); // inicial deshabilitado
        op6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlador.ejecutarRetiro(ultimoMontoSeleccionado[0], ultimaOpcionSeleccionada[0]);
            }
        });

        controlador.setShowInfo(new ShowInfo() {
            @Override
            public void mostrarInfo(String mensaje) {
                JTextAreaShowInfo.setText(mensaje); // muestra el mensaje en el JTextArea
            }
        });
    }

    public static void main(String[] args) {
        new ViewRetirarDinero();
    }
}
