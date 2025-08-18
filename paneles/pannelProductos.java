package paneles;

import javax.swing.*;
import java.awt.*;
import modulos.ModulosProducto;

public class pannelProductos extends JPanel {

    public pannelProductos() {
        
        this.setLayout(new GridLayout(2, 4, 10, 10));
        this.setBackground(Color.WHITE);

        
        this.add(new ModulosProducto("Licuadora", "Q500"));
        this.add(new ModulosProducto("Batidora", "Q350"));
        this.add(new ModulosProducto("Plancha", "Q250"));
        this.add(new ModulosProducto("Cafetera", "Q450"));
        this.add(new ModulosProducto("Tostadora", "Q300"));
        this.add(new ModulosProducto("Microondas", "Q1200"));
        this.add(new ModulosProducto("Refrigeradora", "Q5000"));
        this.add(new ModulosProducto("Ventilador", "Q400"));
    }

    // Si quieres aún mantener encapsulamiento: recargar productos dinámicamente
    public void mostrarProductos(ModulosProducto[] productos) {
        this.removeAll(); // Limpiar panel
        for (ModulosProducto p : productos) {
            this.add(p);
        }
        this.revalidate();
        this.repaint();
    }

    // Para probar
    public static void main(String[] args) {
        JFrame frame = new JFrame("Catálogo de Productos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new pannelProductos());
        frame.setSize(900, 500);
        frame.setVisible(true);
    }
}
