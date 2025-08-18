package paneles;

import javax.swing.*;
import java.awt.*;

public class pannelProductos extends JPanel {

    private JTextArea areaProductos;

    public pannelProductos() {
        this.setLayout(new BorderLayout());
        areaProductos = new JTextArea(15, 30);
        areaProductos.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaProductos);
        this.add(scroll, BorderLayout.CENTER);
    }

    // Encapsulamiento: método para mostrar productos
    public void mostrarProductos(String productos) {
        areaProductos.setText(productos);
    }
}
