package paneles;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class pannelBuscador extends JPanel {

    private JTextField txtBuscar;
    private JButton btnBuscar;

    public pannelBuscador() {
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new FlowLayout());

        JLabel lblBuscar = new JLabel("Buscar producto:");
        txtBuscar = new JTextField(15);
        btnBuscar = new JButton("Buscar");

        this.add(lblBuscar);
        this.add(txtBuscar);
        this.add(btnBuscar);
    }

    // Método para obtener el texto del JTextField (Encapsulamiento)
    public String getTextoBusqueda() {
        return txtBuscar.getText();
    }

    // Permitir que la vista agregue un ActionListener al botón
    public void setActionBuscar(ActionListener listener) {
        btnBuscar.addActionListener(listener);
    }
}
